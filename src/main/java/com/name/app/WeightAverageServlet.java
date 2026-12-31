package com.name.app;

import com.name.app.db.DatabaseManager;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/weight-average")
public class WeightAverageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        javax.servlet.http.HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        int count = 0;
        double avgWeight = 0.0;
        String dbError = null;
        String username = (String) session.getAttribute("user");
        String sql = "SELECT COUNT(*) AS cnt, AVG(weight) AS average_weight FROM bmi_results WHERE username = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt("cnt");
                    avgWeight = rs.getDouble("average_weight");
                }
            }


    } catch (SQLException e) {
            e.printStackTrace();
            dbError = "שגיאה בגישה למסד הנתונים בעת חישוב ממוצע המשקל.";
        }

        out.println("<!DOCTYPE html>");
        out.println("<html dir='rtl' lang='he'>");
        out.println("<head>");
        out.println("  <meta charset='UTF-8'>");
        out.println("  <title>ממוצע משקל</title>");
        out.println("  <style>");
        out.println("    body { background-color: #f0f8ff; font-family: Arial, sans-serif; text-align: center; margin-top: 40px; }");
        out.println("    h1 { color: blue; font-size: 32px; }");
        out.println("    .calculator-img { width: 70px; height: auto; margin-bottom: 10px; }");
        out.println("    .result-box { margin: 20px auto; padding: 15px; border: 1px solid #ccc; width: 300px; background-color: white; border-radius: 6px; }");
        out.println("    .error { color: red; font-weight: bold; }");
        out.println("    a { background-color: #007bff; color: white; padding: 8px 15px; text-decoration: none; border-radius: 4px; font-family: Arial; font-size: 14px; display: inline-block; margin: 5px; }");
        out.println("    a:hover { background-color: #0056b3; }");
        out.println("  </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <img src='https://cdn.supercoloring.com/coloring/2078557/calculator-coloring-page-sm.webp' alt='מחשבון' class='calculator-img'>");
        out.println("    <div style='margin-bottom: 20px;'>");
        out.println("      <a href='bmi'>מחשבון BMI</a>");
        out.println("      <a href='weight-average'>ממוצע משקל</a>");
        out.println("      <a href='bmi-average'>ממוצע BMI</a>");
        out.println("    </div>");
        out.println("    <h1>ממוצע המשקל שלך</h1>");
        out.println("    <div class='result-box'>");
        if (dbError != null) {
            out.println("      <p class='error'>" + dbError + "</p>");
        } else if (count == 0) {
            out.println("      <p>אין עדיין נתוני משקל במערכת.</p>");
        } else {
            out.println("      <p style=\"text-align: center;\">ממוצע המשקל שלך: <strong>" + String.format("%.2f", avgWeight) + "&nbsp;ק\"ג</strong></p>");
        }
        out.println("    </div>");
        out.println("</body></html>");
    }
}

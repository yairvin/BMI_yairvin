package com.name.app;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.name.app.db.DatabaseManager;

@WebServlet("/bmi")
public class BmiCalculatorServlet extends HttpServlet {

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

        String weightParam = request.getParameter("weight");
        String heightParam = request.getParameter("height");

        out.println("<!DOCTYPE html>");
        out.println("<html dir='rtl' lang='he'>");
        out.println("  <head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <title>מחשבון BMI</title>");
        out.println("    <style>");
        out.println("      body { background-color: #f0f8ff; font-family: Arial, sans-serif; text-align: center; margin-top: 40px; }");
        out.println("      h1 { font-size: 32px; color: blue; }");
        out.println("      h2 { font-size: 18px; color: blue; }");
        out.println("      .calculator-img { width: 70px; height: auto; margin-bottom: 10px; }");
        out.println("      .form-group { margin-bottom: 15px; }");
        out.println("      .result { margin: 20px auto; padding: 15px; border: 1px solid #ccc; width: 300px; background-color: white; border-radius: 6px; }");
        out.println("      .error { color: red; font-weight: bold; margin-top: 15px; }");
        out.println("      a, button { background-color: #007bff; color: white; padding: 8px 15px; text-decoration: none; border: none; border-radius: 4px; font-family: Arial; font-size: 14px; cursor: pointer; margin: 5px; display: inline-block; }");
        out.println("      a:hover, button:hover { background-color: #0056b3; }");
        out.println("      input[type='number'] { padding: 6px; margin: 5px; border: 1px solid #ccc; border-radius: 4px; }");
        out.println("    </style>");
        out.println("  </head>");
        out.println("  <body>");

        out.println("    <img src='https://cdn.supercoloring.com/coloring/2078557/calculator-coloring-page-sm.webp' alt='מחשבון' class='calculator-img'>");
        out.println("    <h1>מחשבון BMI</h1>");

        out.println("    <div style='margin-bottom: 20px;'>");
        out.println("      <a href='bmi'>מחשבון BMI</a>");
        out.println("      <a href='weight-average'>ממוצע משקל</a>");
        out.println("      <a href='bmi-average'>ממוצע BMI</a>");
        out.println("    </div>");

        out.println("    <form action='bmi' method='GET'>");
        out.println("      <div class='form-group'>");
        out.println("        <label for='weight'>משקל (ק\"ג):</label>");
        out.println("        <input type='number' step='0.1' min='0.1' id='weight' name='weight' required>");
        out.println("      </div>");
        out.println("      <div class='form-group'>");
        out.println("        <label for='height'>גובה (ס\"מ):</label>");
        out.println("        <input type='number' step='0.1' min='0.1' id='height' name='height' required>");
        out.println("      </div>");
        out.println("      <button type='submit'>חשב BMI</button>");
        out.println("    </form>");

        if (weightParam != null && heightParam != null) {
            try {
                double weight = Double.parseDouble(weightParam);
                double heightCm = Double.parseDouble(heightParam);

                if (weight <= 0 || heightCm <= 0) {
                    out.println("    <p class='error'>שגיאה: נא להזין ערכים חיוביים בלבד עבור משקל וגובה!</p>");
                } else {
                    double heightM = heightCm / 100.0;
                    double bmi = weight / (heightM * heightM);
                    String category;
                    if (bmi < 18.5) {
                        category = "תת-משקל";
                    } else if (bmi < 25.0) {
                        category = "משקל תקין";
                    } else if (bmi < 30.0) {
                        category = "עודף משקל";
                    } else {
                        category = "השמנה";
                    }
                    String username = (String) session.getAttribute("user");
                    String sql = "INSERT INTO bmi_results (username, weight, height, bmi_value, category) VALUES (?, ?, ?, ?, ?)";

                    try (Connection conn = DatabaseManager.getConnection();
                         PreparedStatement pstmt = conn.prepareStatement(sql)) {

                        pstmt.setString(1, username);
                        pstmt.setDouble(2, weight);
                        pstmt.setDouble(3, heightCm);
                        pstmt.setDouble(4, bmi);
                        pstmt.setString(5, category);

                        pstmt.executeUpdate();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    out.println("    <div class='result'>");
                    out.println("      <h3>תוצאה:</h3>");
                    out.println("      <p>תוצאת ה-BMI שלך: <strong>" + String.format("%.2f", bmi) + "</strong></p>");
                    out.println("      <p>הגדרת קטגוריה: <strong>" + category + "</strong></p>");
                    out.println("    </div>");
                }
            } catch (NumberFormatException e) {
                out.println("    <p class='error'>נא להזין מספרים תקינים.</p>");
            }
        }
        out.println("  </body>");
        out.println("</html>");
    }
}
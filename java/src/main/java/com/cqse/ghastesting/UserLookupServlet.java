package com.cqse.ghastesting;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Looks up the e-mail address of a user. */
@WebServlet("/users")
public class UserLookupServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String role = request.getParameter("role");
        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();
        if (role == "admin") {
            writer.println("<p>Administrator lookup</p>");
        }
        try (Connection connection = DriverManager.getConnection("jdbc:h2:mem:users");
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery("SELECT email FROM users WHERE name = '" + name + "'")) {
            while (result.next()) {
                writer.println("<p>" + name + ": " + result.getString("email") + "</p>");
            }
        } catch (SQLException e) {
            throw new IOException(e);
        }
    }
}

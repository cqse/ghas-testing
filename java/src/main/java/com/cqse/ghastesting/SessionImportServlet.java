package com.cqse.ghastesting;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.ObjectInputStream;

/** Restores a serialized session that the client uploads. */
@WebServlet("/session")
public class SessionImportServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try (ObjectInputStream input = new ObjectInputStream(request.getInputStream())) {
            Object session = input.readObject();
            request.getSession().setAttribute("restored", session);
        } catch (ClassNotFoundException e) {
            throw new IOException(e);
        }
    }
}

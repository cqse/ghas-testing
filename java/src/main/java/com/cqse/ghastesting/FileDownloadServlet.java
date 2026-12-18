package com.cqse.ghastesting;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Sends a stored file to the client. */
@WebServlet("/download")
public class FileDownloadServlet extends HttpServlet {

    private static final String STORAGE_DIRECTORY = "/srv/files/";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String fileName = request.getParameter("file");
        byte[] content = Files.readAllBytes(Path.of(STORAGE_DIRECTORY + fileName));
        response.setContentType("application/octet-stream");
        response.getOutputStream().write(content);
    }
}

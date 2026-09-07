package com.mkjckendra.controller.assets;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

public class AssetServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=================================");
        System.out.println("AssetServlet CALLED");
        System.out.println("Request URI : " + request.getRequestURI());
        System.out.println("Path Info   : " + request.getPathInfo());
        System.out.println("=================================");

        String path = request.getPathInfo();

        // rest of your code...

        if (path == null || path.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // Prevent path traversal
        if (path.contains("..")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String resourcePath = "/WEB-INF/assets" + path;

        ServletContext context = getServletContext();

        URL resource = context.getResource(resourcePath);

        if (resource == null) {
            response.sendError(
                HttpServletResponse.SC_NOT_FOUND,
                "Asset not found: " + path
            );
            return;
        }

        String contentType = context.getMimeType(resourcePath);

        if (contentType == null) {
            contentType = getContentType(path);
        }

        response.setContentType(contentType);

        // Browser caching
        response.setHeader(
            "Cache-Control",
            "public, max-age=86400"
        );

        try (InputStream input = resource.openStream();
             OutputStream output = response.getOutputStream()) {

            byte[] buffer = new byte[8192];
            int length;

            while ((length = input.read(buffer)) != -1) {
                output.write(buffer, 0, length);
            }
        }
    }

    private String getContentType(String path) {

        String lower = path.toLowerCase();

        if (lower.endsWith(".css")) {
            return "text/css";
        }

        if (lower.endsWith(".js")) {
            return "application/javascript";
        }

        if (lower.endsWith(".json")) {
            return "application/json";
        }

        if (lower.endsWith(".png")) {
            return "image/png";
        }

        if (lower.endsWith(".jpg") ||
            lower.endsWith(".jpeg")) {
            return "image/jpeg";
        }

        if (lower.endsWith(".gif")) {
            return "image/gif";
        }

        if (lower.endsWith(".svg")) {
            return "image/svg+xml";
        }

        if (lower.endsWith(".ico")) {
            return "image/x-icon";
        }

        if (lower.endsWith(".woff")) {
            return "font/woff";
        }

        if (lower.endsWith(".woff2")) {
            return "font/woff2";
        }

        if (lower.endsWith(".ttf")) {
            return "font/ttf";
        }

        if (lower.endsWith(".map")) {
            return "application/json";
        }

        return "application/octet-stream";
    }
}
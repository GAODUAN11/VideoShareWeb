package org.example.videoshareweb01.servlet;

import org.example.videoshareweb01.model.Video;
import org.example.videoshareweb01.store.InMemoryStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.UUID;

@WebServlet(name = "upload", value = "/upload")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024L * 1024 * 200) // up to 200MB
public class UploadServlet extends HttpServlet {
    private Path uploadDir;

    @Override
    public void init() throws ServletException {
        String up = getServletContext().getRealPath("/uploaded");
        uploadDir = Path.of(up);
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new ServletException(e);
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = (String) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/upload.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = (String) req.getSession().getAttribute("user");
        if (user == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String title = req.getParameter("title");
        String description = req.getParameter("description");
        boolean pub = "public".equals(req.getParameter("visibility"));

        Part filePart = req.getPart("file");
        if (filePart == null || filePart.getSize() == 0) {
            req.setAttribute("error", "Please select a file");
            req.getRequestDispatcher("/WEB-INF/upload.jsp").forward(req, resp);
            return;
        }

        String id = UUID.randomUUID().toString();
        String submitted = Path.of(filePart.getSubmittedFileName()).getFileName().toString();
        String storedName = id + "_" + submitted;
        Path out = uploadDir.resolve(storedName);
        try (InputStream in = filePart.getInputStream(); OutputStream os = Files.newOutputStream(out)) {
            in.transferTo(os);
        }

        Video v = new Video(id, user, title == null ? submitted : title, description == null ? "" : description, pub, storedName, Instant.now());
        InMemoryStore.addVideo(v);

        resp.sendRedirect(req.getContextPath() + "/video?id=" + id);
    }
}

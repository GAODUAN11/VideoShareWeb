package org.example.videoshareweb01.servlet;

import org.example.videoshareweb01.store.InMemoryStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "list", value = "/list")
public class ListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("videos", InMemoryStore.listPublicVideos());
        req.getRequestDispatcher("/WEB-INF/list.jsp").forward(req, resp);
    }
}

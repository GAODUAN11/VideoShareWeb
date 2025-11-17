package org.example.videoshareweb01.servlet;

import org.example.videoshareweb01.model.Video;
import org.example.videoshareweb01.store.InMemoryStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "video", value = "/video")
public class VideoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/list");
            return;
        }
        Video v = InMemoryStore.getVideo(id);
        if (v == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        // permission: if private and not owner, deny
        String user = (String) req.getSession().getAttribute("user");
        if (!v.isPublic() && (user == null || !user.equals(v.getOwner()))) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        req.setAttribute("video", v);
        // placeholder ad slot info
        req.setAttribute("adSlot", "<!-- AD_SLOT: place ad javascript here -->");
        req.getRequestDispatcher("/WEB-INF/video.jsp").forward(req, resp);
    }

    // serve the raw file
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Not used
        resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
    }
}

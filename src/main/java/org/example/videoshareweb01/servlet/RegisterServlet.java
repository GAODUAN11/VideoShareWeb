package org.example.videoshareweb01.servlet;

import org.example.videoshareweb01.model.User;
import org.example.videoshareweb01.store.InMemoryStore;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(name = "register", value = "/register")
public class RegisterServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/register.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if (username == null || password == null || username.isBlank() || password.isBlank()) {
            req.setAttribute("error", "Username and password are required");
            req.getRequestDispatcher("/WEB-INF/register.jsp").forward(req, resp);
            return;
        }

        // hash password with bcrypt
        String hashed = BCrypt.hashpw(password, BCrypt.gensalt());
        User u = new User(username.trim(), hashed);
        boolean ok = InMemoryStore.addUser(u);
        if (!ok) {
            req.setAttribute("error", "Username already exists");
            req.getRequestDispatcher("/WEB-INF/register.jsp").forward(req, resp);
            return;
        }

        // login
        HttpSession session = req.getSession();
        session.setAttribute("user", u.getUsername());
        resp.sendRedirect(req.getContextPath() + "/");
    }
}

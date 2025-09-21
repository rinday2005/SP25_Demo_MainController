package controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import model.User;
import service.UserDao;

import java.io.IOException;

public class LoginServlet extends HttpServlet {

    private UserDao userDao;

    @Override
    public void init() {
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        // Xử lý logout
        if ("logout".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Nếu đã login → điều hướng theo role
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("loggedUser") != null) {
            User user = (User) session.getAttribute("loggedUser");
            if ("admin".equalsIgnoreCase(user.getRole())) {
                resp.sendRedirect(req.getContextPath() + "/users");
            } else {
                resp.sendRedirect(req.getContextPath() + "/user-home.jsp");
            }
            return;
        }

        // Nếu chưa login thì hiển thị login.jsp
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String usernameOrEmail = req.getParameter("usernameOrEmail");
        String password = req.getParameter("password");

        // Dùng userDao instance thay vì static
        User user = userDao.checkLogin1(usernameOrEmail, password);

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("loggedUser", user);
            session.setMaxInactiveInterval(30 * 60); // timeout 30 phút

            if ("admin".equalsIgnoreCase(user.getRole())) {
                resp.sendRedirect(req.getContextPath() + "/users");
            } else {
                resp.sendRedirect(req.getContextPath() + "/user-home.jsp");
            }

        } else {
            req.setAttribute("errorMessage", "Tên đăng nhập hoặc mật khẩu không đúng!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}

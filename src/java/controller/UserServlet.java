package controller;

import model.User;
import service.UserDao;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

public class UserServlet extends HttpServlet {

    private UserDao userDao;

    @Override
    public void init() {
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User logged = (User) session.getAttribute("loggedUser");
        if (!"admin".equalsIgnoreCase(logged.getRole())) {
            // user thường không được phép vào danh sách user
            resp.sendRedirect(req.getContextPath() + "/user-home.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    req.getRequestDispatcher("user-form.jsp").forward(req, resp);
                    break;
                case "edit":
                    showEditForm(req, resp);
                    break;
                case "delete":
                    deleteUser(req, resp);
                    break;
                default:
                    listUsers(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        try {
            switch (action) {
                case "insert":
                    insertUser(req, resp);
                    break;
                case "update":
                    updateUser(req, resp);
                    break;
                default:
                    resp.sendRedirect(req.getContextPath() + "/users");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void listUsers(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        List<User> list = userDao.selectAllUsers();
        req.setAttribute("listUser", list);
        req.getRequestDispatcher("user-list.jsp").forward(req, resp);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        User u = userDao.selectUser(id);
        req.setAttribute("user", u);
        req.getRequestDispatcher("user-form.jsp").forward(req, resp);
    }

    private void insertUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String country = req.getParameter("country");
        String role = req.getParameter("role");
        boolean status = req.getParameter("status") != null;
        String password = req.getParameter("password");
        String dobStr = req.getParameter("dob");
        Date dob = (dobStr == null || dobStr.isEmpty()) ? null : Date.valueOf(dobStr);

        User u = new User(0, username, email, country, role, status, password, dob);
        userDao.insertUser(u);
        resp.sendRedirect(req.getContextPath() + "/users");
    }

    private void updateUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String country = req.getParameter("country");
        String role = req.getParameter("role");
        boolean status = req.getParameter("status") != null;
        String password = req.getParameter("password");
        String dobStr = req.getParameter("dob");
        Date dob = (dobStr == null || dobStr.isEmpty()) ? null : Date.valueOf(dobStr);

        User u = new User(id, username, email, country, role, status, password, dob);
        userDao.updateUser(u);
        resp.sendRedirect(req.getContextPath() + "/users");
    }

    private void deleteUser(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        int id = Integer.parseInt(req.getParameter("id"));
        userDao.deleteUser(id);
        resp.sendRedirect(req.getContextPath() + "/users");
    }
}

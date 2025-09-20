package service;

import dao.DBConnection;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao implements IUserDAO {

    // --- SQL ---
private static final String LOGIN = "SELECT * FROM Users WHERE (username = ? OR email = ?) AND password = ? AND status = 1";
private static final String LOGIN1 = "SELECT * FROM Users WHERE username = ? AND password = ? AND status = 1";
private static final String INSERT_USER = "INSERT INTO Users (username, email, country, role, status, password, dob) VALUES (?, ?, ?, ?, ?, ?, ?)";
private static final String SELECT_USER_BY_ID = "SELECT id, username, email, country, role, status, password, dob FROM Users WHERE id = ?";
private static final String SELECT_ALL_USERS = "SELECT id, username, email, country, role, status, password, dob FROM Users";
private static final String UPDATE_USER = "UPDATE Users SET username = ?, email = ?, country = ?, role = ?, status = ?, password = ?, dob = ? WHERE id = ?";
private static final String DELETE_USER = "DELETE FROM Users WHERE id = ?";


    // ---------- Check login ----------
    public static User checkLogin1(String usernameOrEmail, String password) {
        User us = null;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ptm = con.prepareStatement(LOGIN)) {

            ptm.setString(1, usernameOrEmail);
            ptm.setString(2, usernameOrEmail);
            ptm.setString(3, password);

            try (ResultSet rs = ptm.executeQuery()) {
                if (rs.next()) {
                    us = mapUser(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return us;
    }

    // ---------- CRUD ----------
    @Override
    public void insertUser(User user) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_USER, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getCountry());
            ps.setString(4, user.getRole());
            ps.setBoolean(5, user.isStatus());
            ps.setString(6, user.getPassword());
            if (user.getDob() != null) ps.setDate(7, user.getDob());
            else ps.setNull(7, Types.DATE);

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    user.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public User selectUser(int id) {
        User u = null;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_USER_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = mapUser(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return u;
    }

    @Override
    public List<User> selectAllUsers() {
        List<User> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_USERS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean deleteUser(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_USER)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateUser(User user) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_USER)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getCountry());
            ps.setString(4, user.getRole());
            ps.setBoolean(5, user.isStatus());
            ps.setString(6, user.getPassword());
            if (user.getDob() != null) ps.setDate(7, user.getDob());
            else ps.setNull(7, Types.DATE);
            ps.setInt(8, user.getId());

            return ps.executeUpdate() > 0;
        }
    }

    // ---------- Helper ----------
    private static User mapUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("country"),
                rs.getString("role"),
                rs.getBoolean("status"),
                rs.getString("password"),
                rs.getDate("dob")
        );
    }

    // ---------- Main test ----------
    public static void main(String[] args) {
        UserDao dao = new UserDao();

        // Test selectAll
        List<User> users = dao.selectAllUsers();
        for (User u : users) {
            System.out.println(u);
        }

        // Test select by ID
        User u = dao.selectUser(1);
        System.out.println("User id=1: " + u);

        // Test login
        User login = checkLogin1("chi@gmail.com", "abc@123");
        System.out.println("Login: " + login);
    }
}

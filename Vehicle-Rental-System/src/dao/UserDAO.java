package dao;

import model.User;
import util.DBConnection;
import java.sql.*;

public class UserDAO {

    public void insertUser(User user) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(username, mobile, email, age) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getMobile());
            ps.setString(3, user.getEmail());
            ps.setInt(4, user.getAge());

            ps.executeUpdate();
            System.out.println("User Saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

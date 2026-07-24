package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.DatabaseConnection;

public class LoginDAO {

    public boolean login(String username, String password) {

        String query = "SELECT * FROM Admin WHERE username = ? AND password = ?";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean success = rs.next();

            rs.close();
            ps.close();
            con.close();

            return success;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
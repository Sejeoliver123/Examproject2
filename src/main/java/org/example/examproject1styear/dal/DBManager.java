package org.example.examproject1styear.dal;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.List;
import java.util.ArrayList;
/*
public class UserDAO implements IUser {

    @Override
    public List<User> getAllUser() throws Exception {
        List<User> users = new ArrayList<>();

        try (Connection conn = DBConnector.getStaticConnection();
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT * FROM [User]";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("Id");
                String name = rs.getString("Name");
                String role = rs.getString("Role");

                users.add(new User(id, name, role));
            }

        } catch (Exception e) {
            throw new Exception("Error getting users", e);
        }

        return users;
    }

    @Override
    public User createUser(User user) throws Exception {

        try (Connection conn = DBConnector.getStaticConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO [User] (Name, Role) VALUES (?, ?)",
                     Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getRole());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                return new User(id, user.getName(), user.getRole());
            }

            throw new Exception("Could not create user");

        } catch (Exception e) {
            throw new Exception("Could not create user", e);
        }
    }

    @Override
    public void updateUser(User user) throws Exception {

        try (Connection conn = DBConnector.getStaticConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE [User] SET Name=?, Role=? WHERE Id=?");

            ps.setString(1, user.getName());
            ps.setString(2, user.getRole());
            ps.setInt(3, user.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Could not update user", e);
        }
    }

    @Override
    public void deleteUser(User user) throws Exception {

        try (Connection conn = DBConnector.getStaticConnection()) {

            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM [User] WHERE Id=?");

            ps.setInt(1, user.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            throw new Exception("Could not delete user", e);
        }
    }
}
*/
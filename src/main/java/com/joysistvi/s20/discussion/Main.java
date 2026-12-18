package com.joysistvi.s20.discussion;
import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
       deleteArtist(8);
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void viewArtist() {
        String query = "SELECT * FROM artists";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            while (res.next()) {
                System.out.println("Artist ID: " + res.getInt("id"));
                System.out.println("Artist Name: " + res.getString("name"));
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
            PreparedStatement prep = conn.prepareStatement(query);
            ) {
            prep.setString(1, name);
            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\n Artist " + name + "Added successfully");
                viewArtist();
            } else {
                System.out.println("\n No Artist inserted");
            }
        } catch(Exception e) {
            System.out.println("Create artist error: " + e.getMessage());
            }
    }

    static void updateArtist(int id, String name) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {

            prep.setString(1, name);
            prep.setInt(2, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nUpdate successfully");
                viewArtist();
            } else {
                System.out.println("\n No Artist updated");
            }
        } catch(Exception e) {
            System.out.println("Create artist error: " + e.getMessage());
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nDeleted successfully");
                viewArtist();
            } else {
                System.out.println("\n No Artist deleted");
            }
        } catch(Exception e) {
            System.out.println("Create artist error: " + e.getMessage());
        }
    }
}

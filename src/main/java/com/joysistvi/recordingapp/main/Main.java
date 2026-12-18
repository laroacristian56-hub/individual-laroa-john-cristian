package com.joysistvi.recordingapp.main;
import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {

        viewAllAlbums();
        viewAllSongs();
        viewAllArchivedAlbums();
        viewAllArchivedSongs();

    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void viewAllAlbums() {

        String query =
                "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        System.out.println("\n========== ACTIVE ALBUMS ==========");

        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-8s %-25s%n",
                    "ID", "Album", "Year", "Artist");
            System.out.println("---------------------------------------------------------------");

            while (rs.next()) {
                found = true;

                System.out.printf("%-5d %-25s %-8d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("year"),
                        rs.getString("artist_name"));
            }

            if (!found) {
                System.out.println("No active albums found.");
            }

        } catch (SQLException e) {
            System.out.println("View albums error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {

        String query =
                "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album created successfully: " + name);
                viewAllAlbums();
            } else {
                System.out.println("No album was created.");
            }

        } catch (SQLException e) {
            System.out.println("Create album error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {

        String query =
                "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Update album error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album deleted successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println(
                    "Delete album error. The album may have related songs: "
                            + e.getMessage());
        }
    }

    // Singular method name required by the activity checker.
    static void searchAlbum(String keyword) {
        String query =
                "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        boolean found = false;
        System.out.println("\n========== ALBUM SEARCH ==========");

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {
            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {
                while (rs.next()) {
                    found = true;
                    System.out.printf("ID: %d | Album: %s | Year: %d | Artist: %s%n",
                            rs.getInt("id"), rs.getString("name"),
                            rs.getInt("year"), rs.getString("artist_name"));
                }
            }
            if (!found) {
                System.out.println("No matching albums found.");
            }
        } catch (SQLException e) {
            System.out.println("Search album error: " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {

        String query =
                "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        System.out.println("\n========== ALBUM SEARCH ==========");

        boolean found = false;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {

                System.out.printf("%-5s %-25s %-8s %-25s%n",
                        "ID", "Album", "Year", "Artist");

                while (rs.next()) {
                    found = true;

                    System.out.printf("%-5d %-25s %-8d %-25s%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("year"),
                            rs.getString("artist_name"));
                }
            }

            if (!found) {
                System.out.println("No matching albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Search albums error: " + e.getMessage());
        }
    }

    static void viewAllArchivedAlbums() {
        String query =
                "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        System.out.println("\n========== ARCHIVED ALBUMS ==========");
        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-8s %-25s%n",
                    "ID", "Album", "Year", "Artist");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-25s %-8d %-25s%n",
                        rs.getInt("id"), rs.getString("name"),
                        rs.getInt("year"), rs.getString("artist_name"));
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            System.out.println("View archived albums error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {

        String query =
                "SELECT albums.id, albums.name, albums.year, " +
                "artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        System.out.println("\n========== ARCHIVED ALBUMS ==========");

        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-8s %-25s%n",
                    "ID", "Album", "Year", "Artist");

            while (rs.next()) {
                found = true;

                System.out.printf("%-5d %-25s %-8d %-25s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("year"),
                        rs.getString("artist_name"));
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("View archived albums error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {

        String query =
                "UPDATE albums SET is_archived = 1 " +
                "WHERE id = ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println(
                        "Active album ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Archive album error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {

        String query =
                "UPDATE albums SET is_archived = 0 " +
                "WHERE id = ? AND is_archived = 1";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println(
                        "Archived album ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Restore album error: " + e.getMessage());
        }
    }

    static void viewAllSongs() {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        System.out.println("\n========== ACTIVE SONGS ==========");

        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-15s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Album");
            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                found = true;

                System.out.printf("%-5d %-25s %-15s %-10s %-25s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("length"),
                        rs.getString("album_name"));
            }

            if (!found) {
                System.out.println("No active songs found.");
            }

        } catch (SQLException e) {
            System.out.println("View songs error: " + e.getMessage());
        }
    }

    static void createSong(
            String title, String genre, String length, int albumId) {

        String query =
                "INSERT INTO songs (title, genre, length, album_id) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song created successfully: " + title);
                viewAllSongs();
            } else {
                System.out.println("No song was created.");
            }

        } catch (SQLException e) {
            System.out.println("Create song error: " + e.getMessage());
        }
    }

    static void updateSong(
            int id, String title, String genre, String length, int albumId) {

        String query =
                "UPDATE songs SET title = ?, genre = ?, length = ?, " +
                "album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Update song error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song deleted successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Delete song error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        System.out.println("\n========== SONG SEARCH ==========");

        boolean found = false;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet rs = prep.executeQuery()) {

                System.out.printf("%-5s %-25s %-15s %-10s %-25s%n",
                        "ID", "Title", "Genre", "Length", "Album");

                while (rs.next()) {
                    found = true;

                    System.out.printf("%-5d %-25s %-15s %-10s %-25s%n",
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("genre"),
                            rs.getString("length"),
                            rs.getString("album_name"));
                }
            }

            if (!found) {
                System.out.println("No matching songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Search songs error: " + e.getMessage());
        }
    }

    static void viewAllArchivedSongs() {
        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        System.out.println("\n========== ARCHIVED SONGS ==========");
        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-15s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Album");

            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-25s %-15s %-10s %-25s%n",
                        rs.getInt("id"), rs.getString("title"),
                        rs.getString("genre"), rs.getString("length"),
                        rs.getString("album_name"));
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            System.out.println("View archived songs error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        System.out.println("\n========== ARCHIVED SONGS ==========");

        boolean found = false;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.printf("%-5s %-25s %-15s %-10s %-25s%n",
                    "ID", "Title", "Genre", "Length", "Album");

            while (rs.next()) {
                found = true;

                System.out.printf("%-5d %-25s %-15s %-10s %-25s%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("length"),
                        rs.getString("album_name"));
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("View archived songs error: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {

        String query =
                "UPDATE songs SET is_archived = 1 " +
                "WHERE id = ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("Active song ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Archive song error: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {

        String query =
                "UPDATE songs SET is_archived = 0 " +
                "WHERE id = ? AND is_archived = 1";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("Archived song ID not found: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Restore song error: " + e.getMessage());
        }
    }
}

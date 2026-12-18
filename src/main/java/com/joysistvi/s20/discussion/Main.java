package com.joysistvi.s20.discussion;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewAllArchivedAlbums();
        viewAllArchivedSongs();

        // Examples: replace IDs with values from your own database.
        // searchAlbum("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // -------------------- ARTISTS --------------------

    static void viewArtist() {
        String query = "SELECT id, name FROM artists ORDER BY id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Artists ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name"));
            }
            if (!found) {
                System.out.println("No artists found.");
            }
        } catch (SQLException e) {
            printSqlError("viewArtist", e);
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Artist created successfully.");
                viewArtist();
            } else {
                System.out.println("Artist was not created.");
            }
        } catch (SQLException e) {
            printSqlError("createArtist", e);
        }
    }

    static void updateArtist(int id, String name) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setInt(2, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Artist updated successfully.");
                viewArtist();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("updateArtist", e);
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Artist deleted successfully.");
                viewArtist();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("deleteArtist", e);
        }
    }

    // -------------------- ALBUMS --------------------

    static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, "
                + "artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 0 ORDER BY albums.id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Albums ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name")
                        + " | Year: " + rs.getInt("year")
                        + " | Artist: " + rs.getString("artist_name"));
            }
            if (!found) {
                System.out.println("No active albums found.");
            }
        } catch (SQLException e) {
            printSqlError("viewAllAlbums", e);
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setInt(2, year);
            stmt.setInt(3, artistId);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album created successfully.");
                viewAllAlbums();
            } else {
                System.out.println("Album was not created.");
            }
        } catch (SQLException e) {
            printSqlError("createAlbum", e);
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setInt(2, year);
            stmt.setInt(3, artistId);
            stmt.setInt(4, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album updated successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("updateAlbum", e);
        }
    }

    static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album deleted successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("deleteAlbum", e);
        }
    }

    static void searchAlbum(String keyword) {
        String query = "SELECT albums.id, albums.name, albums.year, "
                + "artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.name LIKE ? AND albums.is_archived = 0 "
                + "ORDER BY albums.id";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + keyword + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("\n--- Album Search ---");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println("ID: " + rs.getInt("id")
                            + " | Name: " + rs.getString("name")
                            + " | Year: " + rs.getInt("year")
                            + " | Artist: " + rs.getString("artist_name"));
                }
                if (!found) {
                    System.out.println("No matching albums found for \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            printSqlError("searchAlbum", e);
        }
    }

    static void searchAlbums(String keyword) {
        searchAlbum(keyword);
    }

    static void viewAllArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, "
                + "artists.name AS artist_name "
                + "FROM albums JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 1 ORDER BY albums.id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Archived Albums ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name")
                        + " | Year: " + rs.getInt("year")
                        + " | Artist: " + rs.getString("artist_name"));
            }
            if (!found) {
                System.out.println("No archived albums found.");
            }
        } catch (SQLException e) {
            printSqlError("viewAllArchivedAlbums", e);
        }
    }

    static void viewArchivedAlbums() {
        viewAllArchivedAlbums();
    }

    static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album archived successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("archiveAlbum", e);
        }
    }

    static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Album restored successfully.");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("restoreAlbum", e);
        }
    }

    // -------------------- SONGS --------------------

    static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 0 ORDER BY songs.id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Songs ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id")
                        + " | Title: " + rs.getString("title")
                        + " | Genre: " + rs.getString("genre")
                        + " | Length: " + rs.getString("length")
                        + " | Archived: " + rs.getInt("is_archived")
                        + " | Album: " + rs.getString("album_name"));
            }
            if (!found) {
                System.out.println("No active songs found.");
            }
        } catch (SQLException e) {
            printSqlError("viewAllSongs", e);
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, title);
            stmt.setString(2, genre);
            stmt.setString(3, length);
            stmt.setInt(4, albumId);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song created successfully.");
                viewAllSongs();
            } else {
                System.out.println("Song was not created.");
            }
        } catch (SQLException e) {
            printSqlError("createSong", e);
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, title);
            stmt.setString(2, genre);
            stmt.setString(3, length);
            stmt.setInt(4, albumId);
            stmt.setInt(5, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song updated successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("updateSong", e);
        }
    }

    static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song deleted successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("deleteSong", e);
        }
    }

    static void searchSong(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "albums.name AS album_name "
                + "FROM songs JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.title LIKE ? AND songs.is_archived = 0 "
                + "ORDER BY songs.id";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + keyword + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("\n--- Song Search ---");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println("ID: " + rs.getInt("id")
                            + " | Title: " + rs.getString("title")
                            + " | Genre: " + rs.getString("genre")
                            + " | Length: " + rs.getString("length")
                            + " | Album: " + rs.getString("album_name"));
                }
                if (!found) {
                    System.out.println("No matching songs found for \"" + keyword + "\".");
                }
            }
        } catch (SQLException e) {
            printSqlError("searchSong", e);
        }
    }

    static void searchSongs(String keyword) {
        searchSong(keyword);
    }

    static void viewAllArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 1 ORDER BY songs.id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Archived Songs ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("ID: " + rs.getInt("id")
                        + " | Title: " + rs.getString("title")
                        + " | Genre: " + rs.getString("genre")
                        + " | Length: " + rs.getString("length")
                        + " | Archived: " + rs.getInt("is_archived")
                        + " | Album: " + rs.getString("album_name"));
            }
            if (!found) {
                System.out.println("No archived songs found.");
            }
        } catch (SQLException e) {
            printSqlError("viewAllArchivedSongs", e);
        }
    }

    static void viewArchivedSongs() {
        viewAllArchivedSongs();
    }

    static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song archived successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("archiveSong", e);
        }
    }

    static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Song restored successfully.");
                viewAllSongs();
            } else {
                System.out.println("No song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            printSqlError("restoreSong", e);
        }
    }

    private static void printSqlError(String method, SQLException e) {
        System.err.println("Database error in " + method + ": " + e.getMessage());
    }
}
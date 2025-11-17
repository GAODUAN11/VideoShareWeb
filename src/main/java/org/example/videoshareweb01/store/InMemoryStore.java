package org.example.videoshareweb01.store;

import org.example.videoshareweb01.model.User;
import org.example.videoshareweb01.model.Video;

import java.sql.*;
import java.time.Instant;
import java.util.*;

public class InMemoryStore {
    // Now backed by MySQL via DB helper. Methods map to simple SQL operations.
    static {
        try {
            DB.init();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Users
    public static boolean addUser(User u) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            // duplicate key or other error
            return false;
        }
    }

    public static User getUser(String username) {
        String sql = "SELECT username, password FROM users WHERE username = ?";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("username"), rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            // ignore
        }
        return null;
    }

    // Videos
    public static void addVideo(Video v) {
        String sql = "INSERT INTO videos (id, owner, title, description, is_public, filename, uploaded_at) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, v.getId());
            ps.setString(2, v.getOwner());
            ps.setString(3, v.getTitle());
            ps.setString(4, v.getDescription());
            ps.setInt(5, v.isPublic() ? 1 : 0);
            ps.setString(6, v.getFilename());
            ps.setTimestamp(7, Timestamp.from(v.getUploadedAt()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Collection<Video> listPublicVideos() {
        List<Video> res = new ArrayList<>();
        String sql = "SELECT id, owner, title, description, is_public, filename, uploaded_at FROM videos WHERE is_public = 1 ORDER BY uploaded_at DESC";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                res.add(mapRowToVideo(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    public static Collection<Video> listAllVideosByUser(String username) {
        List<Video> res = new ArrayList<>();
        String sql = "SELECT id, owner, title, description, is_public, filename, uploaded_at FROM videos WHERE owner = ? ORDER BY uploaded_at DESC";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) res.add(mapRowToVideo(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    public static Video getVideo(String id) {
        String sql = "SELECT id, owner, title, description, is_public, filename, uploaded_at FROM videos WHERE id = ?";
        try (Connection c = DB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRowToVideo(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    private static Video mapRowToVideo(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String owner = rs.getString("owner");
        String title = rs.getString("title");
        String desc = rs.getString("description");
        boolean pub = rs.getInt("is_public") == 1;
        String filename = rs.getString("filename");
        Timestamp ts = rs.getTimestamp("uploaded_at");
        Instant uploaded = ts != null ? ts.toInstant() : Instant.now();
        return new Video(id, owner, title, desc, pub, filename, uploaded);
    }
}

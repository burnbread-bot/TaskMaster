import java.sql.*;
import java.util.*;

public class TugasDAO {
    public static List<Tugas> getAllTugas(int userId) {
        List<Tugas> tugasList = new ArrayList<>();
        String sql = "SELECT * FROM tugas WHERE user_id = ? ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                tugasList.add(new Tugas(
                    rs.getInt("id_tugas"),
                    rs.getInt("user_id"),
                    rs.getObject("id_pengingat") != null ? rs.getInt("id_pengingat") : null,
                    rs.getObject("id_kategori") != null ? rs.getInt("id_kategori") : null,
                    rs.getString("deskripsi"),
                    rs.getTimestamp("tenggat_waktu"),
                    rs.getString("prioritas"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tugasList;
    }
    
    public static boolean tambahTugas(Tugas tugas) {
        String sql = "INSERT INTO tugas (user_id, id_pengingat, id_kategori, deskripsi, tenggat_waktu, prioritas, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, tugas.getUserId());
            if (tugas.getIdPengingat() != null) {
                stmt.setInt(2, tugas.getIdPengingat());
            } else {
                stmt.setNull(2, Types.INTEGER);
            }
            if (tugas.getIdKategori() != null) {
                stmt.setInt(3, tugas.getIdKategori());
            } else {
                stmt.setNull(3, Types.INTEGER);
            }
            stmt.setString(4, tugas.getDeskripsi());
            stmt.setTimestamp(5, tugas.getTenggat_waktu());
            stmt.setString(6, tugas.getPrioritas());
            stmt.setString(7, tugas.getStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean editTugas(Tugas tugas) {
        String sql = "UPDATE tugas SET id_kategori = ?, deskripsi = ?, tenggat_waktu = ?, prioritas = ?, status = ? WHERE id_tugas = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            if (tugas.getIdKategori() != null) {
                stmt.setInt(1, tugas.getIdKategori());
            } else {
                stmt.setNull(1, Types.INTEGER);
            }
            stmt.setString(2, tugas.getDeskripsi());
            stmt.setTimestamp(3, tugas.getTenggat_waktu());
            stmt.setString(4, tugas.getPrioritas());
            stmt.setString(5, tugas.getStatus());
            stmt.setInt(6, tugas.getIdTugas());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean hapusTugas(int idTugas) {
        String sql = "DELETE FROM tugas WHERE id_tugas = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idTugas);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static List<Tugas> sortTugas(int userId, String sortBy) {
        String sql = "SELECT * FROM tugas WHERE user_id = ? ORDER BY ";
        
        switch(sortBy) {
            case "Prioritas":
                sql += "FIELD(prioritas, 'Tinggi', 'Sedang', 'Rendah')";
                break;
            case "Tenggat":
                sql += "tenggat_waktu ASC";
                break;
            case "Status":
                sql += "status";
                break;
            default:
                sql += "created_at DESC";
        }
        
        List<Tugas> tugasList = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                tugasList.add(new Tugas(
                    rs.getInt("id_tugas"),
                    rs.getInt("user_id"),
                    rs.getObject("id_pengingat") != null ? rs.getInt("id_pengingat") : null,
                    rs.getObject("id_kategori") != null ? rs.getInt("id_kategori") : null,
                    rs.getString("deskripsi"),
                    rs.getTimestamp("tenggat_waktu"),
                    rs.getString("prioritas"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tugasList;
    }
}
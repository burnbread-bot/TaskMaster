import java.sql.*;
import java.util.*;

public class KategoriDAO {
    public static List<Kategori> getAllKategori() {
        List<Kategori> kategoriList = new ArrayList<>();
        String sql = "SELECT * FROM kategori";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                kategoriList.add(new Kategori(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("deskripsi_kategori")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kategoriList;
    }
    
    public static Kategori getKategoriById(int id) {
        String sql = "SELECT * FROM kategori WHERE id_kategori = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Kategori(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("deskripsi_kategori")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
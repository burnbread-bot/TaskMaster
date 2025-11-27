import java.sql.Timestamp;

public class Tugas {
    private int idTugas;
    private int userId;
    private Integer idPengingat;
    private Integer idKategori;
    private String deskripsi;
    private Timestamp tenggat_waktu;
    private String prioritas;
    private String status;
    private Timestamp createdAt;
    
    public Tugas(int idTugas, int userId, Integer idPengingat, Integer idKategori, 
                 String deskripsi, Timestamp tenggat_waktu, String prioritas, 
                 String status, Timestamp createdAt) {
        this.idTugas = idTugas;
        this.userId = userId;
        this.idPengingat = idPengingat;
        this.idKategori = idKategori;
        this.deskripsi = deskripsi;
        this.tenggat_waktu = tenggat_waktu;
        this.prioritas = prioritas;
        this.status = status;
        this.createdAt = createdAt;
    }
    
    // Getters
    public int getIdTugas() { 
        return idTugas; 
    }
    
    public int getUserId() { 
        return userId; 
    }
    
    public Integer getIdPengingat() { 
        return idPengingat; 
    }
    
    public Integer getIdKategori() { 
        return idKategori; 
    }
    
    public String getDeskripsi() { 
        return deskripsi; 
    }
    
    public Timestamp getTenggat_waktu() { 
        return tenggat_waktu; 
    }
    
    public String getPrioritas() { 
        return prioritas; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public Timestamp getCreatedAt() { 
        return createdAt; 
    }
    
    // Setters
    public void setDeskripsi(String deskripsi) { 
        this.deskripsi = deskripsi; 
    }
    
    public void setTenggat_waktu(Timestamp tenggat_waktu) { 
        this.tenggat_waktu = tenggat_waktu; 
    }
    
    public void setPrioritas(String prioritas) { 
        this.prioritas = prioritas; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}
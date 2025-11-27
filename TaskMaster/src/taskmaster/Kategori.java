public class Kategori {
    private int idKategori;
    private String namaKategori;
    private String deskripsiKategori;
    
    public Kategori(int idKategori, String namaKategori, String deskripsiKategori) {
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.deskripsiKategori = deskripsiKategori;
    }
    
    public int getIdKategori() { 
        return idKategori; 
    }
    
    public String getNamaKategori() { 
        return namaKategori; 
    }
    
    public String getDeskripsiKategori() { 
        return deskripsiKategori; 
    }
    
    @Override
    public String toString() { 
        return namaKategori; 
    }
}
import java.sql.Date;
import java.sql.Time;

public class Pengingat {
    private int idPengingat;
    private Date tanggalPengingat;
    private Time waktuPengingat;
    private boolean isActive;
    
    public Pengingat(int idPengingat, Date tanggalPengingat, Time waktuPengingat, boolean isActive) {
        this.idPengingat = idPengingat;
        this.tanggalPengingat = tanggalPengingat;
        this.waktuPengingat = waktuPengingat;
        this.isActive = isActive;
    }
    
    public int getIdPengingat() { 
        return idPengingat; 
    }
    
    public Date getTanggalPengingat() { 
        return tanggalPengingat; 
    }
    
    public Time getWaktuPengingat() { 
        return waktuPengingat; 
    }
    
    public boolean isActive() { 
        return isActive; 
    }
}
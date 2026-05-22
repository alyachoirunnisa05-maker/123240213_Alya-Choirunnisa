package model;

public class Karyawan implements KaryawanInterface{

    private int id;
    private String nama;
    private String posisi;
    private double kontribusi;
    private double kedisplinan;
    private double kerjasama;
    private double nilai_akhir;
    private String status;

    public Karyawan()
    {
        
    }
    
    public Karyawan (String nama, String posisi, double kontribusi, double kedisiplinan, double kerjasama)
    {
        this.nama = nama;
        this.posisi = posisi;
        this.kontribusi = kontribusi;
        this.kedisplinan = kedisiplinan;
        this.kerjasama = kerjasama;
        this.nilai_akhir = hitungNilai_Akhir();
    }

    @Override
    public double hitungNilai_Akhir() {
        return ((kontribusi * 0.30) + (kedisiplinan * 0.30) + kerjasama * 0.40);
    }
    
    public int getId()
    {
        return id;
    }
    
    public void setId()
    {
        this.id = id;
    }
    
    public String getNama()
    {
        return nama;
    }
    
    public void setNama()
    {
        this.nama = nama;
    }
    
    public String getPosisi()
    {
        return posisi;
    }
    
    public void setPosisi()
    {
        this.posisi = posisi;
    }
    
    public double getKontribusi()
    {
        return kontribusi;
    }
    
    public void setKontribusi()
    {
        this.kontribusi = kontribusi;
    }
    
    public double getKedisiplinan()
    {
        return kedisplinan;
    }
    
    public void setKedisiplinan()
    {
        this.kedisplinan = kedisplinan;
    }
    
    public double getKerjasama()
    {
        return kerjasama;
    }
    
    public void setKerjasama()
    {
        this.kerjasama = kerjasama;
    }
    
    public double getNilai_akhir()
    {
        return nilai_akhir;
    }
    
    public void setNilai_akhir()
    {
        this.nilai_akhir = nilai_akhir;
    }
    
}

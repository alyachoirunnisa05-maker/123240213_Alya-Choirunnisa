package controller;

import database.Koneksi;
import java.sql.*;
import model.Karyawan;
import java.util.List;
import java.util.ArrayList;

public class KaryawanController {
    
    Connection conn;
    public KaryawanController()
    {
       conn = Koneksi.getConnection();         
    }
    
    public List getKaryawan()
    {
        List listKaryawan = new ArrayList<>();
        try {
            Statement statement = conn.createStatement();
            String query = "SELECT * FROM karyawan_db";
            
            ResultSet rs = statement.executeQuery(query);
            
            while (rs.next()) {
                Karyawan k = new Karyawan();
                k.setId(rs.getInt("id"));
                k.setString(rs.getString("nama"));
                k.setString(rs.getString("posisi"));
                k.setDouble(rs.getDouble("kontribusi"));
                k.setDouble(rs.getDouble("kedisiplinan"));
                k.setDouble(rs.getDouble("kerjasama"));
                k.setDouble(rs.getDouble("nilai_akhir"));
                k.setString(rs.getString("status"));
                
                listKaryawan.add(k);
                statement.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return listKaryawan;
    }
    
    public void insert(String nama, String posisi, double kontribusi, double kedisiplinan, double kerjasama, double nilai_akhir)
    {
        try {
            
            String query = "INSERT INTO karyawan_db(nama, posisi, kontribusi, kedisiplinan, kerjasama, nilai_akhir, status" + "VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement st = conn.prepareStatement(query);
            st.setString(1, nama);
            st.setString(2, posisi);
            st.setDouble(3, kontribusi);
            st.setDouble(4, kedisiplinan);
            st.setDouble(5, kerjasama);
            st.setDouble(6, nilai_akhir);
            
            st.executeUpdate();
            System.out.println("Data berhasil ditambahkan!");
            st.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getLocalizedMessage());
        }
    }
    
    public void update(Karyawan k)
    {
        String query = "UPDATE karyawan_db SET nama=?, posisi=?, kontribusi=?, kedisiplinan=?, kerjasama=?, nilai_akhir=?, status=? WHERE id=?";
        
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, k.getNama());
            ps.setString(2, k.getPosisi());
            ps.setDouble(3, k.kontribusi());
            ps.setDouble(4, k.kedisiplinan());
            ps.setDouble(5, k.kerjasama());
            ps.setDouble(6, k.nilai_akhir());
            ps.setInt(8, getId());
            
            ps.executeUpdate();
            System.out.println("Data berhasil diupdate!");
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void deleteKaryawan(int id)
    {
        String query = "DELETE FROM karyawan_db WHERE id=?";
        try {
            PreparedStatement ps = conn.preparedStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Data berhasil dihapus!");
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

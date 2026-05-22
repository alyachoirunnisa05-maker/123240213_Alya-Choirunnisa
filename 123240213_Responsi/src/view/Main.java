Swing(JFrame)

package view;

import controller.KaryawanController;
import database.Koneksi;
import model.Karyawan;
import javax.swing.*;
import java.util.List;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;

public class Main extends javax.swing.JFrame{

    controller.KaryawanController = new KaryawanController();
    DefaultTableModel model;
    List karyawanList;
    
    int selectedId = -1;
    
    public Main()
    {
        initComponents();
        showKaryawan();
    }
    
    private void showKaryawan() {
        String[] kolom = {"id", "nama", "posisi", "kontribusi", "kedisiplinan", "kerjasama", "nilai_akhir", "status"}; 
        model = new DefaultTableModel (null, kolom);
        karyawanList = model.getKaryawan();
        
        for(Object k : karyawanList)
        {
            Object[] data = 
            {
                k.getNama(), k.getPosisi(), k.getKontribusi(), k.getKedisiplinan(), k.getKerjasama(), k.getNilai_akhir();
            };
            
            model.addRow(data);
        }
        tableKaryawan.setModel(model);
    }

    @SuppressWarnings("unchecked")
    
    private void initComponents() {
        JScrollPane1 = new javax.swing.JScrollPane();
        tableMovie = new javax.swing.JTable();
        txtNama = new javax.swing.JTextField();
    }
        
    public static void main(String[] args) {
        // TODO code application logic here
    }

}
package konfigdb;

import java.sql.*;
import javax.swing.JOptionPane;

public class crud {

    public Connection koneksiDB;
    private String username = "root";
    private String password = "";
    private String jdbcurl = "jdbc:mysql://localhost:3306/pbo_pertanian";
    public String varluas, varproduksi, varproduktivitas = null;
    public boolean cekpadi = false;

    // koneksi dibuka sekali saat objek dibuat
    public crud() {
        try {
            Driver mysqlDriver = new com.mysql.jdbc.Driver();
            DriverManager.deregisterDriver(mysqlDriver);
            this.koneksiDB = DriverManager.getConnection(jdbcurl, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            System.err.print(e.getMessage());
        }
    }

    // ===== Tabel 1: padi =====
       public void simpanPadi(String tahun, int luas, int produksi, double produktivitas) {
        try {
            this.cekpadi = false; // reset dulu tiap kali dipanggil
            String sqlCari = "select * from padi where tahun=?";
            PreparedStatement cari = koneksiDB.prepareStatement(sqlCari);
            cari.setString(1, tahun);
            ResultSet data = cari.executeQuery();
            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat tahun");
                this.cekpadi = true;
                this.varluas = data.getString("luas_panen");
                this.varproduksi = data.getString("produksi");
                this.varproduktivitas = data.getString("produktivitas");
            } else {
                String sql = "insert into padi (tahun, luas_panen, produksi, produktivitas) "
                        + "value (?, ?, ?, ?)";
                PreparedStatement ps = koneksiDB.prepareStatement(sql);
                ps.setString(1, tahun);
                ps.setInt(2, luas);
                ps.setInt(3, produksi);
                ps.setDouble(4, produktivitas);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
           public void ubahPadi(String tahun, int luas, int produksi, double produktivitas) {
        try {
            String sql = "update padi set luas_panen=?, produksi=?, produktivitas=? "
                    + "where tahun=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, luas);
            ps.setInt(2, produksi);
            ps.setDouble(3, produktivitas);
            ps.setString(4, tahun);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    public void hapusPadi(String tahun) {
        try {
            String sql = "delete from padi where tahun=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, tahun);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil di hapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===== Tabel 2: ikan_nila =====
    public void simpanIkan(String tahun, int produksi) {
        try {
            String sql = "insert into ikan_nila (tahun, produksi) value (?, ?)";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, tahun);
            ps.setInt(2, produksi);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusIkan(String tahun) {
        try {
            String sql = "delete from ikan_nila where tahun=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, tahun);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil di hapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===== Tabel 5: lahan_desa =====
    public void simpanLahan(String desa, double pembenihan, double pendederan,
            double pembesaran, double minaPadi) {
        try {
            String sql = "insert into lahan_desa (desa, pembenihan, pendederan, "
                    + "pembesaran, mina_padi) value (?, ?, ?, ?, ?)";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, desa);
            ps.setDouble(2, pembenihan);
            ps.setDouble(3, pendederan);
            ps.setDouble(4, pembesaran);
            ps.setDouble(5, minaPadi);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusLahan(String desa) {
        try {
            String sql = "delete from lahan_desa where desa=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, desa);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "data berhasil di hapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
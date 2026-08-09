package CRUD.DB;

import CRUD.Model.Buku;
import java.sql.*;
import java.util.ArrayList;

public class BukuDB {

    private static final String URL = DatabaseConfig.get("DB_URL");
    private static final String USER = DatabaseConfig.get("DB_USER");
    private static final String PASSWORD = DatabaseConfig.get("DB_PASSWORD");

    private ArrayList<Buku> listBuku = new ArrayList<>();

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD); // membuka koneksi ke DB
    }

    public ArrayList<Buku> getAll() { // MySQL > RS > loop > Arraylist > GUI
        listBuku.clear();
        try {
            Connection cn = getConnection();
            ResultSet rs = cn.createStatement().executeQuery("SELECT * FROM akademik.buku"); // mengambil data dari DB
            while (rs.next()) {
                listBuku.add(new Buku(
                        rs.getString(1), rs.getString(2),
                        rs.getString(3), rs.getString(4),
                        rs.getString(5)
                ));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal getAll: " + e.getMessage());
        }
        return listBuku;
    }

    public boolean tambah(Buku b) {
        try {
            Connection cn = getConnection();
            // Masukkan data baru ke tabel dengan 5 nilai yang dikirim dari form
            String sql = "INSERT INTO buku"
                    + "(kode_eksemplar,judul,nama_pengarang,penerbit,tempat_terbit) "
                    + "VALUES (?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql); // cara agar aman mengirim query ke DB
            ps.setString(1, b.getKodeEksemplar());
            ps.setString(2, b.getJudul());
            ps.setString(3, b.getNamaPengarang());
            ps.setString(4, b.getPenerbit());
            ps.setString(5, b.getTempatTerbit());
            ps.executeUpdate(); // melakukan perubahan di DB 
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal tambah: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Buku b) {
        try {
            Connection cn = getConnection();
            // Ubah semua kolom kecuali id, tapi hanya pada baris yang id_Anggota nya sesuai
            String sql = "UPDATE buku SET judul=?,nama_pengarang=?,penerbit=?,tempat_terbit=? WHERE kode_eksemplar=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, b.getJudul());
            ps.setString(2, b.getNamaPengarang());
            ps.setString(3, b.getPenerbit());
            ps.setString(4, b.getTempatTerbit());
            ps.setString(5, b.getKodeEksemplar());
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal update: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(String kodeEksemplar) {
        try {
            Connection cn = getConnection();
            // Hapus baris yang id_Anggota nya sesuai dengan yang dikirim
            String sql = "DELETE FROM buku WHERE kode_eksemplar=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, kodeEksemplar);
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal hapus: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Buku> cari(String keyword) { // String sql → prepareStatement → setString (isi ?) → executeQuery → ResultSet
        ArrayList<Buku> hasil = new ArrayList<>();
        try {
            Connection cn = getConnection();
            // Ambil semua data yang mengandung keyword di kolom nama, id, fakultas, dll
            String sql = "SELECT * FROM buku WHERE "
                    + "LOWER(kode_eksemplar) LIKE ? OR "
                    + "LOWER(judul) LIKE ? OR "
                    + "LOWER(nama_pengarang) LIKE ? OR "
                    + "LOWER(penerbit) LIKE ? OR "
                    + "LOWER(tempat_terbit) LIKE ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            String kw = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ps.setString(4, kw);
            ps.setString(5, kw);

            ResultSet rs = ps.executeQuery(); // hasil query disimpan sama rs
            while (rs.next()) {
                hasil.add(new Buku(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5)
                ));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal cari: " + e.getMessage());
        }
        return hasil;
    }
}

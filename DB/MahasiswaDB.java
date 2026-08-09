package CRUD.DB;

import CRUD.Model.Mahasiswa;
import java.sql.*;
import java.util.ArrayList;

public class MahasiswaDB {
    private static final String URL = DatabaseConfig.get("DB_URL");
    private static final String USER = DatabaseConfig.get("DB_USER");
    private static final String PASSWORD = DatabaseConfig.get("DB_PASSWORD");

    private ArrayList<Mahasiswa> listMahasiswa = new ArrayList<>();

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD); // membuka koneksi ke DB
    }

    public ArrayList<Mahasiswa> getAll() { // MySQL > RS > loop > Arraylist > GUI
        listMahasiswa.clear();
        try {
            Connection cn = getConnection();
            ResultSet rs = cn.createStatement().executeQuery("SELECT * FROM data_mahasiswa"); // mengambil data dari DB
            while (rs.next()) {
                listMahasiswa.add(new Mahasiswa(
                        rs.getString(1), rs.getString(2),
                        rs.getInt(3), rs.getString(4),
                        rs.getString(5), rs.getString(6),
                        rs.getString(7), rs.getString(8)));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal getAll: " + e.getMessage());
        }
        return listMahasiswa;
    }

    public boolean tambah(Mahasiswa m) {
        try {
            Connection cn = getConnection();
            // Masukkan data baru ke tabel dengan 8 nilai yang dikirim dari form
            String sql = "INSERT INTO data_mahasiswa" +
                    "(id_Anggota,nama,angkatan,fakultas,departemen,strata,program_studi,seleksi_masuk) " +
                    "VALUES (?,?,?,?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql); // cara agar aman mengirim query ke DB
            ps.setString(1, m.getIdAnggota());
            ps.setString(2, m.getNama());
            ps.setInt(3, m.getAngkatan());
            ps.setString(4, m.getFakultas());
            ps.setString(5, m.getDepartemen());
            ps.setString(6, m.getStrata());
            ps.setString(7, m.getProgramStudi());
            ps.setString(8, m.getSeleksiMasuk());
            ps.executeUpdate(); // melakukan perubahan di DB
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal tambah: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Mahasiswa m) {
        try {
            Connection cn = getConnection();
            // Ubah semua kolom kecuali id, tapi hanya pada baris yang id_Anggota nya sesuai
            String sql = "UPDATE data_mahasiswa SET nama=?,angkatan=?,fakultas=?,departemen=?,strata=?,program_studi=?,seleksi_masuk=? WHERE id_Anggota=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, m.getNama());
            ps.setInt(2, m.getAngkatan());
            ps.setString(3, m.getFakultas());
            ps.setString(4, m.getDepartemen());
            ps.setString(5, m.getStrata());
            ps.setString(6, m.getProgramStudi());
            ps.setString(7, m.getSeleksiMasuk());
            ps.setString(8, m.getIdAnggota());
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal update: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(String idAnggota) {
        try {
            Connection cn = getConnection();
            // Hapus baris yang id_Anggota nya sesuai dengan yang dikirim
            String sql = "DELETE FROM data_mahasiswa WHERE id_Anggota=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, idAnggota);
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal hapus: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Mahasiswa> cari(String keyword) { // String sql → prepareStatement → setString (isi ?) →
                                                       // executeQuery → ResultSet
        ArrayList<Mahasiswa> hasil = new ArrayList<>();
        try {
            Connection cn = getConnection();
            // Ambil semua data yang mengandung keyword di kolom nama, id, fakultas, dll
            String sql = "SELECT * FROM data_mahasiswa WHERE LOWER(nama) LIKE ? OR LOWER(id_Anggota) LIKE ? OR LOWER(fakultas) LIKE ? OR LOWER(departemen) LIKE ? OR LOWER(strata) LIKE ? OR LOWER(seleksi_masuk) LIKE ? OR LOWER(program_studi) LIKE ? OR CAST(angkatan AS CHAR) LIKE ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            String kw = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ps.setString(4, kw);
            ps.setString(5, kw);
            ps.setString(6, kw);
            ps.setString(7, kw);
            ps.setString(8, kw);

            ResultSet rs = ps.executeQuery(); // hasil query disimpan sama rs
            while (rs.next()) {
                hasil.add(new Mahasiswa(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8)));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal cari: " + e.getMessage());
        }
        return hasil;
    }
}

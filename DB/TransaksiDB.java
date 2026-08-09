package CRUD.DB;

import java.sql.*;
import java.util.ArrayList;
import CRUD.Model.Transaksi;

public class TransaksiDB {

    private static final String URL = DatabaseConfig.get("DB_URL");
    private static final String USER = DatabaseConfig.get("DB_USER");
    private static final String PASSWORD = DatabaseConfig.get("DB_PASSWORD");

    private ArrayList<Transaksi> listTransaksi = new ArrayList<>();

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Ambil semua data
    public ArrayList<Transaksi> getAll() {
        listTransaksi.clear();
        try {
            Connection cn = getConnection();
            ResultSet rs = cn.createStatement()
                    .executeQuery("SELECT * FROM akademik.transaksi");
            while (rs.next()) {
                listTransaksi.add(new Transaksi(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8),
                        rs.getString(9),
                        rs.getString(10),
                        rs.getString(11),
                        rs.getString(12),
                        rs.getString(13),
                        rs.getString(14),
                        rs.getDate(15), // tgl_pinjam
                        rs.getDate(16), // tgl_harus_kembali
                        rs.getDate(17), // tgl_kembali (bisa null)
                        rs.getString(18),
                        rs.getString(19)));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal getAll: " + e.getMessage());
        }
        return listTransaksi;
    }

    // Tambah data
    public boolean tambah(Transaksi t) {
        try {
            Connection cn = getConnection();
            String sql = "INSERT INTO transaksi (id_anggota, nama_anggota, angkatan, fakultas, "
                    + "departemen, strata, program_studi, seleksi_masuk, kode_eksemplar, "
                    + "judul, nama_pengarang, penerbit, tempat_terbit, tgl_pinjam, "
                    + "tgl_harus_kembali, tgl_kembali, nik_petugas, nama_petugas) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, t.getIdAnggota());
            ps.setString(2, t.getNamaAnggota());
            ps.setInt(3, t.getAngkatan());
            ps.setString(4, t.getFakultas());
            ps.setString(5, t.getDepartemen());
            ps.setString(6, t.getStrata());
            ps.setString(7, t.getProgramStudi());
            ps.setString(8, t.getSeleksiMasuk());
            ps.setString(9, t.getKodeEksemplar());
            ps.setString(10, t.getJudul());
            ps.setString(11, t.getNamaPengarang());
            ps.setString(12, t.getPenerbit());
            ps.setString(13, t.getTempatTerbit());
            ps.setDate(14, t.getTglPinjam());
            ps.setDate(15, t.getTglHarusKembali());
            ps.setDate(16, t.getTglKembali());
            ps.setString(17, t.getNikPetugas());
            ps.setString(18, t.getNamaPetugas());
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal tambah: " + e.getMessage());
            return false;
        }
    }

    // Update data
    public boolean update(Transaksi t) {
        try {
            Connection cn = getConnection();
            String sql = "UPDATE transaksi SET id_anggota=?, nama_anggota=?, angkatan=?, "
                    + "fakultas=?, departemen=?, strata=?, program_studi=?, seleksi_masuk=?, "
                    + "kode_eksemplar=?, judul=?, nama_pengarang=?, penerbit=?, tempat_terbit=?, "
                    + "tgl_pinjam=?, tgl_harus_kembali=?, tgl_kembali=?, nik_petugas=?, nama_petugas=? "
                    + "WHERE id=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, t.getIdAnggota());
            ps.setString(2, t.getNamaAnggota());
            ps.setInt(3, t.getAngkatan());
            ps.setString(4, t.getFakultas());
            ps.setString(5, t.getDepartemen());
            ps.setString(6, t.getStrata());
            ps.setString(7, t.getProgramStudi());
            ps.setString(8, t.getSeleksiMasuk());
            ps.setString(9, t.getKodeEksemplar());
            ps.setString(10, t.getJudul());
            ps.setString(11, t.getNamaPengarang());
            ps.setString(12, t.getPenerbit());
            ps.setString(13, t.getTempatTerbit());
            ps.setDate(14, t.getTglPinjam());
            ps.setDate(15, t.getTglHarusKembali());
            ps.setDate(16, t.getTglKembali());
            ps.setString(17, t.getNikPetugas());
            ps.setString(18, t.getNamaPetugas());
            ps.setInt(19, t.getId()); // WHERE
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal update: " + e.getMessage());
            return false;
        }
    }

    // Hapus data
    public boolean hapus(int id) {
        try {
            Connection cn = getConnection();
            PreparedStatement ps = cn.prepareStatement(
                    "DELETE FROM transaksi WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal hapus: " + e.getMessage());
            return false;
        }
    }

    // Cari data
    public ArrayList<Transaksi> cari(String keyword) {
        ArrayList<Transaksi> hasil = new ArrayList<>();
        try {
            Connection cn = getConnection();
            String sql = "SELECT * FROM transaksi WHERE "
                    + "LOWER(id_anggota) LIKE ? OR "
                    + "LOWER(nama_anggota) LIKE ? OR "
                    + "LOWER(judul) LIKE ? OR "
                    + "LOWER(kode_eksemplar) LIKE ? OR "
                    + "LOWER(nama_petugas) LIKE ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            String kw = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ps.setString(4, kw);
            ps.setString(5, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new Transaksi(
                        rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getInt(4), rs.getString(5), rs.getString(6),
                        rs.getString(7), rs.getString(8), rs.getString(9),
                        rs.getString(10), rs.getString(11), rs.getString(12),
                        rs.getString(13), rs.getString(14), rs.getDate(15),
                        rs.getDate(16), rs.getDate(17), rs.getString(18),
                        rs.getString(19)));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal cari: " + e.getMessage());
        }
        return hasil;
    }
}

package CRUD.DB;

import CRUD.Model.Petugas;
import java.sql.*;
import java.util.ArrayList;

public class PetugasDB {

    private static final String URL = DatabaseConfig.get("DB_URL");
    private static final String USER = DatabaseConfig.get("DB_USER");
    private static final String PASSWORD = DatabaseConfig.get("DB_PASSWORD");

    private ArrayList<Petugas> listPetugas = new ArrayList<>();

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public ArrayList<Petugas> getAll() {
        listPetugas.clear();
        try {
            Connection cn = getConnection();
            ResultSet rs = cn.createStatement()
                    .executeQuery("SELECT * FROM akademik.petugas");
            while (rs.next()) {
                listPetugas.add(new Petugas(
                        rs.getString("nik_petugas"),
                        rs.getString("nama_petugas"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("nomor")));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal getAll: " + e.getMessage());
        }
        return listPetugas;
    }

    public boolean tambah(Petugas p) {
        try {
            Connection cn = getConnection();
            String sql = "INSERT INTO petugas (nik_petugas, nama_petugas, username, password, nomor) "
                    + "VALUES (?,?,?,?,?)";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNikPetugas());
            ps.setString(2, p.getNamaPetugas());
            ps.setString(3, p.getUsername());
            ps.setString(4, p.getPassword());
            ps.setString(5, p.getNomorHp());
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal tambah: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Petugas p) {
        try {
            Connection cn = getConnection();
            String sql = "UPDATE petugas SET nama_petugas=?, username=?, password=?, nomor=? "
                    + "WHERE nik_petugas=?";
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, p.getNamaPetugas());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getPassword());
            ps.setString(4, p.getNomorHp());
            ps.setString(5, p.getNikPetugas()); // WHERE
            ps.executeUpdate();
            cn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Gagal update: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(String nikPetugas) {
        try {
            Connection cn = getConnection();

            String sql = "DELETE FROM petugas WHERE nik_petugas=?";
            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, nikPetugas.trim());

            int rowsAffected = ps.executeUpdate();

            System.out.println("Rows affected: " + rowsAffected);

            ps.close();
            cn.close();

            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Gagal hapus: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Petugas> cari(String keyword) {
        ArrayList<Petugas> hasil = new ArrayList<>();
        try {
            Connection cn = getConnection();
            String sql = "SELECT * FROM petugas WHERE "
                    + "LOWER(nik_petugas) LIKE ? OR "
                    + "LOWER(nama_petugas) LIKE ? OR "
                    + "LOWER(username) LIKE ? OR "
                    + "LOWER(nomor) LIKE ?";
            PreparedStatement ps = cn.prepareStatement(sql);
            String kw = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ps.setString(4, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                hasil.add(new Petugas(
                        rs.getString("nik_petugas"),
                        rs.getString("nama_petugas"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("nomor")));
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Gagal cari: " + e.getMessage());
        }
        return hasil;
    }
}

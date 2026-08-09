package CRUD.Model;

public class Petugas {
    private String nikPetugas;
    private String namaPetugas;
    private String nomorHp;
    private String username;
    private String password;

    public Petugas(String nikPetugas, String namaPetugas, String username, String password, String nomorHp) {
        this.nikPetugas = nikPetugas;
        this.namaPetugas = namaPetugas;
        this.username = username;
        this.password = password;
        this.nomorHp = nomorHp;
    }

    public String getNikPetugas() {
        return nikPetugas;
    }

    public void setNikPetugas(String nikPetugas) {
        this.nikPetugas = nikPetugas;
    }

    public String getNamaPetugas() {
        return namaPetugas;
    }

    public void setNamaPetugas(String namaPetugas) {
        this.namaPetugas = namaPetugas;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public void setNoHp(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

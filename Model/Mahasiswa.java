package CRUD.Model;

public class Mahasiswa {
    private String idAnggota;
    private String nama;
    private int angkatan;
    private String fakultas;
    private String departemen;
    private String strata;
    private String programStudi;
    private String seleksiMasuk;
    
    public Mahasiswa(String idAnggota, String nama, int angkatan, String fakultas, String departemen,
        String strata, String programStudi, String seleksiMasuk) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.angkatan = angkatan;
        this.fakultas = fakultas;
        this.departemen = departemen;
        this.strata = strata;
        this.programStudi = programStudi;
        this.seleksiMasuk = seleksiMasuk;
    }

    public String getIdAnggota() {
        return idAnggota;
    }

    public void setIdAnggota(String idAnggota) {
        this.idAnggota = idAnggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getAngkatan() {
        return angkatan;
    }

    public void setAngkatan(int angkatan) {
        this.angkatan = angkatan;
    }

    public String getFakultas() {
        return fakultas;
    }

    public void setFakultas(String fakultas) {
        this.fakultas = fakultas;
    }

    public String getDepartemen() {
        return departemen;
    }

    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }

    public String getStrata() {
        return strata;
    }

    public void setStrata(String strata) {
        this.strata = strata;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getSeleksiMasuk() {
        return seleksiMasuk;
    }

    public void setSeleksiMasuk(String seleksiMasuk) {
        this.seleksiMasuk = seleksiMasuk;
    }

    
}


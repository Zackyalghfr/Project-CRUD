package CRUD.Model;

import java.sql.Date;

public class Transaksi {

    private int id;
    private String idAnggota;
    private String namaAnggota;
    private int angkatan;
    private String fakultas;
    private String departemen;
    private String strata;
    private String programStudi;
    private String seleksiMasuk;
    private String kodeEksemplar;
    private String judul;
    private String namaPengarang;
    private String penerbit;
    private String tempatTerbit;
    private Date tglPinjam;
    private Date tglHarusKembali;
    private Date tglKembali;
    private String nikPetugas;
    private String namaPetugas;

    public Transaksi(
            int id,
            String idAnggota,
            String namaAnggota,
            int angkatan,
            String fakultas,
            String departemen,
            String strata,
            String programStudi,
            String seleksiMasuk,
            String kodeEksemplar,
            String judul,
            String namaPengarang,
            String penerbit,
            String tempatTerbit,
            Date tglPinjam,
            Date tglHarusKembali,
            Date tglKembali,
            String nikPetugas,
            String namaPetugas
    ) {
        this.id = id;
        this.idAnggota = idAnggota;
        this.namaAnggota = namaAnggota;
        this.angkatan = angkatan;
        this.fakultas = fakultas;
        this.departemen = departemen;
        this.strata = strata;
        this.programStudi = programStudi;
        this.seleksiMasuk = seleksiMasuk;
        this.kodeEksemplar = kodeEksemplar;
        this.judul = judul;
        this.namaPengarang = namaPengarang;
        this.penerbit = penerbit;
        this.tempatTerbit = tempatTerbit;
        this.tglPinjam = tglPinjam;
        this.tglHarusKembali = tglHarusKembali;
        this.tglKembali = tglKembali;
        this.nikPetugas = nikPetugas;
        this.namaPetugas = namaPetugas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIdAnggota() {
        return idAnggota;
    }

    public void setIdAnggota(String idAnggota) {
        this.idAnggota = idAnggota;
    }

    public String getNamaAnggota() {
        return namaAnggota;
    }

    public void setNamaAnggota(String namaAnggota) {
        this.namaAnggota = namaAnggota;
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

    public String getKodeEksemplar() {
        return kodeEksemplar;
    }

    public void setKodeEksemplar(String kodeEksemplar) {
        this.kodeEksemplar = kodeEksemplar;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getNamaPengarang() {
        return namaPengarang;
    }

    public void setNamaPengarang(String namaPengarang) {
        this.namaPengarang = namaPengarang;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getTempatTerbit() {
        return tempatTerbit;
    }

    public void setTempatTerbit(String tempatTerbit) {
        this.tempatTerbit = tempatTerbit;
    }

    public Date getTglPinjam() {
        return tglPinjam;
    }

    public void setTglPinjam(Date tglPinjam) {
        this.tglPinjam = tglPinjam;
    }

    public Date getTglHarusKembali() {
        return tglHarusKembali;
    }

    public void setTglHarusKembali(Date tglHarusKembali) {
        this.tglHarusKembali = tglHarusKembali;
    }

    public Date getTglKembali() {
        return tglKembali;
    }

    public void setTglKembali(Date tglKembali) {
        this.tglKembali = tglKembali;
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

}

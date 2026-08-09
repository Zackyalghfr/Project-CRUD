package CRUD.Model;

public class Buku {

    private String kodeEksemplar;
    private String judul;
    private String penerbit;
    private String namaPengarang;
    private String tempatTerbit;

    public Buku(String kodeEksemplar,
            String judul,
            String namaPengarang,
            String penerbit,
            String tempatTerbit) {

        this.kodeEksemplar = kodeEksemplar;
        this.judul = judul;
        this.namaPengarang = namaPengarang;
        this.penerbit = penerbit;
        this.tempatTerbit = tempatTerbit;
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

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getNamaPengarang() {
        return namaPengarang;
    }

    public void setNamaPengarang(String namaPengarang) {
        this.namaPengarang = namaPengarang;
    }

    public String getTempatTerbit() {
        return tempatTerbit;
    }

    public void setTempatTerbit(String tempatTerbit) {
        this.tempatTerbit = tempatTerbit;
    }

}

public class Obat {
    protected String namaObat;
    protected int harga;
    protected int stok;
    protected int idObat;

    //Constructor (Poin 2A)
    public Obat(int idObat, String namaObat, int harga, int stok) {
        this.namaObat = namaObat;
        this.harga = harga;
        this.stok = stok;
        this.idObat = idObat;
    }
}

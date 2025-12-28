public class ObatDetail extends Obat {
    private String jenisObat;
    private String tglKadaluarsa;

    public ObatDetail (int idObat, String namaObat, String jenisObat, int harga, int stok, String tglKadaluarsa) {
        super(idObat, namaObat, harga, stok); //pemanggilan constructor SuperClass
        this.jenisObat = jenisObat;
        this.tglKadaluarsa = tglKadaluarsa;
    }

    //Enkapsulasi (getter akses data)
    public int getId() {return idObat;}
    public String getNama() {return namaObat;}
    public String getJenis() {return jenisObat;}
    public int getHarga() {return harga;}
    public int getStok() {return stok;}
    public String getTgl() {return tglKadaluarsa;} 
}

import java.sql.*;
import java.util.ArrayList; //Collection Framework (poin 2G)
import java.util.Scanner;
import java.text.SimpleDateFormat; //Date manipulation (poin 2E)
import java.util.Date;

public class SistemApotek implements ApotekInterface {
    private Connection conn = DatabaseConfig.getConnection();
    private Scanner input = new Scanner(System.in);

    // Kode warna ANSI
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    @Override
    public void tambahObat(){
        try {
            System.out.println("\n--- Tambah Data Obat ---");
            System.out.println("Masukkan nama Obat: ");
            String nama = input.nextLine();

            //String manipulation (Poin 2E)
            nama = nama.toUpperCase();

            System.out.println("Jenis (Keras/Bebas): ");
            String jenis = input.nextLine();
            System.out.println("Harga Satuan: ");
            int harga = input.nextInt();
            System.out.println("Jumlah Stok: ");
            int stok = input.nextInt();
            input.nextLine(); //clear buffer

            //Date manipulation (Poin 2E)
            String tgl = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

            //JDBC Create (Insert) (Poin 2H)
            String sql = "INSERT INTO obat (nama_obat, jenis_obat, harga, stok, tgl_kadaluarsa) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nama);
            pstmt.setString(2, jenis);
            pstmt.setInt(3, harga);
            pstmt.setInt(4, stok);
            pstmt.setString(5, tgl);

            pstmt.executeUpdate();
            System.out.println(GREEN + "Data " + nama + " berhasil masuk ke database." + RESET);
        
        } catch (Exception e) {
            //Expection handling
            System.out.println(RED + "Gagal Input data: " + e.getMessage() + RESET);
        } 
    }

    @Override
    public void tampilkanObat() {
        //ArrayList (Collection Framework) (Poin 2G)
        ArrayList<ObatDetail> listObat = new ArrayList<>();

        try {
            //JDBC Read (Select)
            String sql = "SELECT * FROM obat";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            //Perulangan (while) (poin 2D)
            while (rs.next()) {
                ObatDetail ob = new ObatDetail(
                    rs.getInt("id_obat"),
                    rs.getString("nama_obat"),
                    rs.getString("jenis_obat"),
                    rs.getInt("harga"),
                    rs.getInt("stok"),
                    rs.getString("tgl_kadaluarsa")
                );
                listObat.add(ob);
            }

            System.out.println("\n--- STOK OBAT APOTEK MEDISIA FARMA ---");
            System.out.println("--------------------------------------------------");

            //Perulangan (for-each)
            for (ObatDetail o : listObat) {
                //Perhitungan Matematika (Harga + Pajak 11%)
                double hargaPajak = o.getHarga() + (o.getHarga() * 0.11);

                System.out.println("ID: " + o.getId() + " | Obat: " + o.getNama() + " [" + o.getJenis() + "]");
                System.out.println("Stok: " + o.getStok() + " | Harga+PPN: Rp" + hargaPajak);
                System.out.println("--------------------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println(RED + "Error saat menampilkan data: " + e.getMessage() + RESET);
        } 
    }

    @Override
    public void ubahObat() {
        try {
            System.out.print("\nMasukkan ID Obat yang mau di-update harganya: ");
            int id = input.nextInt();
            System.out.print("Masukkan Harga Baru: ");
            int hargaBaru = input.nextInt();

            //JDBC Update
            String sql = "UPDATE obat SET harga = ? WHERE id_obat = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, hargaBaru);
            pstmt.setInt(2, id);

            int rowsAffected = pstmt.executeUpdate();

            //Percabangan
            if (rowsAffected > 0) {
                System.out.println(GREEN + "Harga berhasil di-update." + RESET);
            } else {
                System.out.println(RED + "ID Obat not found." + RESET);
            }
        
        } catch (Exception e) {
            System.out.println(RED + "gagal update: " + e.getMessage() + RESET);
        }
    }

    @Override
    public void hapusObat() {
        try {
            System.out.println("\nMasukkan ID Obat yang ingin dihapus: ");
            int id = input.nextInt();

            //JDBC Delete
            String sql = "DELETE FROM obat WHERE id_obat = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);

            pstmt.executeUpdate();
            System.out.println(GREEN + "Data obat ID " + id + " sudah dihapus dari sistem." + RESET);

        } catch (Exception e) {
            System.out.println(RED + "Gagal menghapus data: " + e.getMessage() + RESET);
        }
    }
    
}

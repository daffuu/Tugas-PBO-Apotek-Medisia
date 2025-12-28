import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Inisialisasi Object Implementasi
        SistemApotek apotek = new SistemApotek();
        Scanner menuInput = new Scanner(System.in);
        boolean running = true;

        System.out.println("============================================");
        System.out.println("       WELCOME TO APOTEK MEDISIA FARMA      ");
        System.out.println("============================================");

        //Perulangan (while) menu utama (poin 2D)
        while (running) {
            System.out.println("\nMENU UTAMA:");
            System.out.println("1. Tambah Data Obat");
            System.out.println("2. Tampilkan Stok Obat");
            System.out.println("3. Update Harga Obat");
            System.out.println("4. Hapus Data Obat");
            System.out.println("0. Keluar Aplikasi");
            System.out.print("Pilih menu [0-4]: ");

            String pilihan = menuInput.nextLine();

            //Percabangan (Swtich-case) (poin 2D)
            switch (pilihan) {
                case "1":
                    apotek.tambahObat();
                    break;
                case "2":
                    apotek.tampilkanObat();
                    break;
                case "3":
                    apotek.ubahObat();
                    break;
                case "4":
                    apotek.hapusObat();
                    break;
                case "0":
                    System.out.println("Terimakasih! Program Selesai.");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia, coba lagi!");
            }
        }
        menuInput.close();
    }
}

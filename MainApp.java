
import java.time.LocalDate;
import java.util.Scanner;

// Class utama program
public class MainApp {

    public static void main(String[] args) {

        // Scanner untuk menu
        Scanner menu = new Scanner(System.in);

        // Membuat objek service
        SuratService service = new SuratService();

        // Variabel pilihan menu
        int pilihan;

        // Manipulasi String
        String judul = "sistem arsip surat";
        System.out.println(judul.toUpperCase());

        // Menampilkan tanggal hari ini
        LocalDate today = LocalDate.now();
        System.out.println("Tanggal hari ini: " + today);

        // Perulangan menu
        do {
            System.out.println("\n=== MENU ARSIP SURAT ===");
            System.out.println("1. Tambah Surat");
            System.out.println("2. Lihat Surat");
            System.out.println("3. Ubah Surat");
            System.out.println("4. Hapus Surat");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            // Input pilihan user
            pilihan = menu.nextInt();

            // Percabangan menu
            switch (pilihan) {
                case 1 -> service.create();
                case 2 -> service.read();
                case 3 -> service.update();
                case 4 -> service.delete();
                case 5 -> System.out.println("Program selesai");
                default -> System.out.println("Menu tidak tersedia");
            }

        } while (pilihan != 5); // Loop selama belum keluar
    }
}

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

// Class SuratService mengimplementasikan CRUDService
public class SuratService implements CRUDService {

    // Scanner untuk input user
    Scanner input = new Scanner(System.in);

    // Collection untuk menyimpan objek surat
    ArrayList<Surat> listSurat = new ArrayList<>();
    

    // Method untuk menambah data surat
    public void create() {
        try {
            // Membuka koneksi database
            Connection c = Koneksi.getConnection();

            // Input data surat
            System.out.print("ID Surat: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Nomor Surat: ");
            String nomor = input.nextLine();

            System.out.print("Tanggal Surat: ");
            String tanggal = input.nextLine();
            System.out.println("Debug: Tanggal yang diterima = '" + tanggal + "'");

            System.out.print("Perihal: ");
            String perihal = input.nextLine();

            System.out.print("Pengirim / Tujuan: ");
            String relasi = input.nextLine();

            // Input tipe surat
            System.out.println("Tipe Surat:");
            System.out.println("1. Surat Masuk");
            System.out.println("2. Surat Keluar");
            System.out.print("Pilih: ");
            int tipe = input.nextInt();
            input.nextLine();
            String tipeSurat = (tipe == 1) ? "MASUK" : "KELUAR";

            // Menyimpan ke database
           String sql = "INSERT INTO surat (id, nomor_surat, tanggal, perihal, relasi, tipe_surat) VALUES (?,?,?,?,?,?)";
           PreparedStatement ps = c.prepareStatement(sql);
           ps.setInt(1, id);
           ps.setString(2, nomor);       // nomor_surat
           ps.setString(3, tanggal);     // tanggal
           ps.setString(4, perihal);     // perihal
           ps.setString(5, relasi);      // relasi 
           ps.setString(6, tipeSurat);   // tipe_surat
           ps.executeUpdate();
            input.nextLine();

            if (tipeSurat.equals("MASUK")) {
            listSurat.add(new SuratMasuk(id, nomor, tanggal, perihal, relasi));
        } else {
            listSurat.add(new SuratKeluar(id, nomor, tanggal, perihal, relasi));
        }

            // Menampilkan pesan berhasil
            System.out.println("Data surat berhasil disimpan");

        } catch (Exception e) {
            System.out.println("Gagal menyimpan data surat");
            e.printStackTrace();
        }
        
    }

    // Method untuk menampilkan data surat
    public void read() {
        try {
            // Membuka koneksi database
            Connection c = Koneksi.getConnection();

            // Membuat statement SQL
            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM surat");

            // Variabel untuk menghitung jumlah surat
            int total = 0;

            // Perulangan untuk membaca data
            while (rs.next()) {
                total++; // Perhitungan matematika
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("tipe_surat") + " | " +
                    rs.getString("nomor_surat") + " | " +
                    rs.getString("tanggal") + " | " +
                    rs.getString("perihal") + " | " +
                    rs.getString("relasi")
                );
            }

            // Menampilkan total surat
            System.out.println("Total surat: " + total);
            System.out.println("Berhasil menampilkan data");

        } catch (Exception e) {
            // Menangani error
            System.out.println("Gagal menampilkan data");
        }
    }

    // Method untuk mengubah data surat
    public void update() {
        try {
            // Membuka koneksi database
            Connection c = Koneksi.getConnection();

            // Input ID surat yang akan diubah
            System.out.print("ID Surat yang diubah: ");
            int id = input.nextInt();
            input.nextLine();

            // Input perihal baru
            System.out.print("Perihal baru: ");
            String perihal = input.nextLine();

            // Query update data
            String sql = "UPDATE surat SET perihal=? WHERE id=?";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, perihal);
            ps.setInt(2, id);
            ps.executeUpdate();

            // Pesan berhasil
            System.out.println("Data surat berhasil diupdate");

        } catch (Exception e) {
            // Menangani error
            System.out.println("Gagal mengupdate data");
        }
    }

    // Method untuk menghapus data surat
    public void delete() {
        try {
            // Membuka koneksi database
            Connection c = Koneksi.getConnection();

            // Input ID surat yang akan dihapus
            System.out.print("ID Surat yang dihapus: ");
            int id = input.nextInt();

            // Query delete data
            String sql = "DELETE FROM surat WHERE id=?";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            // Pesan berhasil
            System.out.println("Data surat berhasil dihapus");

        } catch (Exception e) {
            // Menangani error
            System.out.println("Gagal menghapus data");
        }
    }
}


// Class SuratKeluar mewarisi class Surat
public class SuratKeluar extends Surat {

    // Atribut khusus surat keluar
    private String tujuan;

    // Constructor SuratKeluar
    public SuratKeluar(int id, String nomor, String tanggal, String perihal, String tujuan) {
        super(id, nomor, tanggal, perihal, "KELUAR"); // Memanggil constructor superclass
        this.tujuan = tujuan;
    }
}


// Class SuratMasuk mewarisi class Surat
public class SuratMasuk extends Surat {

    // Atribut khusus surat masuk
    private String pengirim;

    // Constructor SuratMasuk
    public SuratMasuk(int id, String nomor, String tanggal, String perihal, String pengirim) {
        super(id, nomor, tanggal, perihal,"MASUK"); // Memanggil constructor superclass
        this.pengirim = pengirim;
    }
}

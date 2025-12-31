
// Class Surat sebagai superclass
public class Surat {

    // Atribut umum surat
    protected int id;
    protected String nomorSurat;
    protected String tanggal;
    protected String perihal;
    protected String tipeSurat;

    // Constructor untuk inisialisasi objek Surat
    public Surat(int id, String nomorSurat, String tanggal, String perihal, String tipeSurat) {
        this.id = id;
        this.nomorSurat = nomorSurat;
        this.tanggal = tanggal;
        this.perihal = perihal;
        this.tipeSurat = tipeSurat;
    }
}

package id.my.keuangan.model;

/**
 * Kategori - CLASS (Modul 2)
 * Menyimpan data kategori transaksi.
 * Contoh: Makan, Transportasi, Gaji, Freelance, dll.
 */
public class Kategori {

    private String idKategori;
    private String namaKategori;
    private String jenisKategori; // "PEMASUKAN" atau "PENGELUARAN"
    private String ikon;          // emoji atau simbol untuk GUI

    // Constructor
    public Kategori(String idKategori, String namaKategori,
                    String jenisKategori, String ikon) {
        this.idKategori   = idKategori;
        setNamaKategori(namaKategori);
        setJenisKategori(jenisKategori);
        this.ikon = (ikon == null || ikon.isEmpty()) ? "📁" : ikon;
    }

    // Getter
    public String getIdKategori()    { return idKategori; }
    public String getNamaKategori()  { return namaKategori; }
    public String getJenisKategori() { return jenisKategori; }
    public String getIkon()          { return ikon; }

    // Setter dengan validasi
    public void setNamaKategori(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            this.namaKategori = "Lainnya";
        } else {
            this.namaKategori = nama.trim();
        }
    }

    public void setJenisKategori(String jenis) {
        if ("PEMASUKAN".equalsIgnoreCase(jenis) || "PENGELUARAN".equalsIgnoreCase(jenis)) {
            this.jenisKategori = jenis.toUpperCase();
        } else {
            this.jenisKategori = "PENGELUARAN"; // default
        }
    }

    public void setIkon(String ikon) {
        this.ikon = ikon;
    }

    @Override
    public String toString() {
        return ikon + " " + namaKategori + " (" + jenisKategori + ")";
    }
}
package id.my.keuangan.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Transaksi - ABSTRACT CLASS (Modul 6 - Abstraction)
 *
 * Parent class untuk semua jenis transaksi.
 * Tidak bisa dibuat objeknya langsung (new Transaksi() → ERROR!)
 *
 * Menerapkan:
 * - Modul 2  : Class, Constructor, Method
 * - Modul 3  : Encapsulation (private + getter/setter dengan validasi)
 * - Modul 6  : Abstract class + abstract method
 */
public abstract class Transaksi implements ITransaksiable {

    // ===== PRIVATE PROPERTIES (Encapsulation - Modul 3) =====
    private String idTransaksi;
    private String deskripsi;
    private double jumlah;
    private LocalDate tanggal;
    private Kategori kategori;

    // ===== CONSTRUCTOR =====
    public Transaksi(String idTransaksi, String deskripsi, double jumlah,
                     LocalDate tanggal, Kategori kategori) {
        this.idTransaksi = idTransaksi;
        setDeskripsi(deskripsi);
        setJumlah(jumlah);
        this.tanggal = (tanggal != null) ? tanggal : LocalDate.now();
        this.kategori = kategori;
    }

    // ===== GETTER =====
    public String getIdTransaksi() { return idTransaksi; }
    public String getDeskripsi()   { return deskripsi; }
    public double getJumlah()      { return jumlah; }
    public LocalDate getTanggal()  { return tanggal; }
    public Kategori getKategori()  { return kategori; }

    public String getTanggalFormatted() {
        return tanggal.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // ===== SETTER WITH VALIDATION (Encapsulation - Modul 3) =====
    public void setDeskripsi(String deskripsi) {
        if (deskripsi == null || deskripsi.trim().isEmpty()) {
            this.deskripsi = "Tidak ada deskripsi";
        } else {
            this.deskripsi = deskripsi.trim();
        }
    }

    public void setJumlah(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("[!] Jumlah harus lebih dari 0. Diset ke 0.");
            this.jumlah = 0;
        } else {
            this.jumlah = jumlah;
        }
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = (tanggal != null) ? tanggal : LocalDate.now();
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    // ===== ABSTRACT METHODS (Modul 6) =====
    // Subclass WAJIB mengimplementasikan ini!

    // Abstract method #1: mendapatkan jenis transaksi
    public abstract String getJenis();

    // ===== CONCRETE METHOD =====
    @Override
    public String toString() {
        return String.format("[%s] %s | %s | Rp%.2f | %s | %s",
                idTransaksi, getJenis(), deskripsi, jumlah,
                getTanggalFormatted(),
                (kategori != null ? kategori.getNamaKategori() : "-"));
    }
}
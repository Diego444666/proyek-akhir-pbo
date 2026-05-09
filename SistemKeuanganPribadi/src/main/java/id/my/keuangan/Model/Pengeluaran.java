package id.my.keuangan.model;

import java.time.LocalDate;

/**
 * Pengeluaran - SUBCLASS dari Transaksi (Modul 4 - Inheritance)
 *
 * Relasi: Pengeluaran IS-A Transaksi ✅
 */
public class Pengeluaran extends Transaksi {

    private String metodePembayaran; // Cash, Transfer, Kartu, dll
    private boolean isPenting;       // pengeluaran wajib atau tidak

    // Constructor
    public Pengeluaran(String idTransaksi, String deskripsi, double jumlah,
                       LocalDate tanggal, Kategori kategori,
                       String metodePembayaran, boolean isPenting) {
        super(idTransaksi, deskripsi, jumlah, tanggal, kategori);
        setMetodePembayaran(metodePembayaran);
        this.isPenting = isPenting;
    }

    // Getter & Setter
    public String getMetodePembayaran() { return metodePembayaran; }
    public boolean isPenting()          { return isPenting; }

    public void setMetodePembayaran(String metode) {
        this.metodePembayaran = (metode == null || metode.trim().isEmpty()) ? "Cash" : metode.trim();
    }
    public void setIsPenting(boolean isPenting) { this.isPenting = isPenting; }

    // ===== IMPLEMENTASI ABSTRACT METHOD dari Transaksi =====
    @Override
    public String getJenis() {
        return "PENGELUARAN";
    }

    // ===== IMPLEMENTASI METHOD dari Interface ITransaksiable =====
    @Override
    public String getInfo() {
        return String.format("❌ PENGELUARAN | %s | Metode: %s | Rp%.2f | %s | %s",
                getDeskripsi(), metodePembayaran, getJumlah(),
                getTanggalFormatted(), isPenting ? "Wajib" : "Tidak Wajib");
    }

    @Override
    public double getDampakSaldo() {
        // Pengeluaran mengurangi saldo → negatif
        return -getJumlah();
    }
}
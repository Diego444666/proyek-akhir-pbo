package id.my.keuangan.model;

import java.time.LocalDate;

/**
 * Pemasukan - SUBCLASS dari Transaksi (Modul 4 - Inheritance)
 *
 * Relasi: Pemasukan IS-A Transaksi ✅
 *
 * Implements:
 * - extends Transaksi     → mewarisi abstract class
 * - implements ITransaksiable → sudah di-implement via Transaksi
 */
public class Pemasukan extends Transaksi {

    private String sumberPemasukan; // Gaji, Freelance, Bonus, dll

    // Constructor
    public Pemasukan(String idTransaksi, String deskripsi, double jumlah,
                     LocalDate tanggal, Kategori kategori, String sumberPemasukan) {
        super(idTransaksi, deskripsi, jumlah, tanggal, kategori);
        this.sumberPemasukan = (sumberPemasukan == null || sumberPemasukan.trim().isEmpty())
                ? "Lainnya" : sumberPemasukan.trim();
    }

    // Getter & Setter
    public String getSumberPemasukan() { return sumberPemasukan; }
    public void setSumberPemasukan(String sumber) {
        this.sumberPemasukan = (sumber == null || sumber.trim().isEmpty()) ? "Lainnya" : sumber.trim();
    }

    // ===== IMPLEMENTASI ABSTRACT METHOD dari Transaksi =====
    @Override
    public String getJenis() {
        return "PEMASUKAN";
    }

    // ===== IMPLEMENTASI METHOD dari Interface ITransaksiable =====
    @Override
    public String getInfo() {
        return String.format("✅ PEMASUKAN | %s | Sumber: %s | Rp%.2f | %s",
                getDeskripsi(), sumberPemasukan, getJumlah(), getTanggalFormatted());
    }

    @Override
    public double getDampakSaldo() {
        // Pemasukan menambah saldo → positif
        return getJumlah();
    }
}
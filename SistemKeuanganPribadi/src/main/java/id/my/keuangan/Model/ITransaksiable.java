package id.my.keuangan.model;

/**
 * ITransaksiable - INTERFACE (Modul 6 - Abstraction)
 *
 * Kontrak yang wajib dipenuhi semua jenis transaksi.
 * Minimal 2 method sesuai syarat modul.
 */
public interface ITransaksiable {

    // Method 1: mendapatkan info lengkap transaksi
    String getInfo();

    // Method 2: mendapatkan dampak ke saldo (positif = pemasukan, negatif = pengeluaran)
    double getDampakSaldo();
}
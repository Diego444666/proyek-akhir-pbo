package id.my.keuangan.manager;

import id.my.keuangan.model.Kategori;
import id.my.keuangan.model.Pemasukan;
import id.my.keuangan.model.Pengeluaran;
import id.my.keuangan.model.Transaksi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TransaksiManager - mengelola semua transaksi keuangan
 *
 * Menerapkan Modul 7 (Collection):
 * - List<Transaksi>              → menyimpan semua transaksi (ArrayList)
 * - Map<String, Double>          → total per kategori (HashMap)
 * - Map<String, List<Transaksi>> → transaksi dikelompokkan per kategori
 *
 * Menerapkan Modul 5 (Polymorphism):
 * - Method Overloading pada cariTransaksi()
 */
public class TransaksiManager {

    // ===== COLLECTION - Modul 7 =====
    // List untuk menyimpan semua transaksi
    private List<Transaksi> daftarTransaksi;

    // List untuk kategori yang tersedia
    private List<Kategori> daftarKategori;

    private int counterID;

    public TransaksiManager() {
        this.daftarTransaksi = new ArrayList<>();
        this.daftarKategori  = new ArrayList<>();
        this.counterID = 1;
        isiKategoriAwal();
        isiDataAwal();
    }

    // ===== SETUP DATA AWAL =====
    private void isiKategoriAwal() {
        daftarKategori.add(new Kategori("KAT001", "Gaji",         "PEMASUKAN",   "💰"));
        daftarKategori.add(new Kategori("KAT002", "Freelance",    "PEMASUKAN",   "💻"));
        daftarKategori.add(new Kategori("KAT003", "Bonus",        "PEMASUKAN",   "🎁"));
        daftarKategori.add(new Kategori("KAT004", "Makan & Minum","PENGELUARAN", "🍱"));
        daftarKategori.add(new Kategori("KAT005", "Transportasi", "PENGELUARAN", "🚗"));
        daftarKategori.add(new Kategori("KAT006", "Belanja",      "PENGELUARAN", "🛍️"));
        daftarKategori.add(new Kategori("KAT007", "Kesehatan",    "PENGELUARAN", "🏥"));
        daftarKategori.add(new Kategori("KAT008", "Hiburan",      "PENGELUARAN", "🎮"));
        daftarKategori.add(new Kategori("KAT009", "Tabungan",     "PENGELUARAN", "🏦"));
        daftarKategori.add(new Kategori("KAT010", "Lainnya",      "PENGELUARAN", "📁"));
    }

    private void isiDataAwal() {
        Kategori gaji = cariKategoriById("KAT001");
        Kategori makan = cariKategoriById("KAT004");
        Kategori transport = cariKategoriById("KAT005");
        Kategori freelance = cariKategoriById("KAT002");

        daftarTransaksi.add(new Pemasukan(
                buatID(), "Gaji Bulan Mei", 5000000,
                LocalDate.of(2025, 5, 1), gaji, "Gaji"));

        daftarTransaksi.add(new Pengeluaran(
                buatID(), "Makan Siang", 25000,
                LocalDate.of(2025, 5, 2), makan, "Cash", false));

        daftarTransaksi.add(new Pengeluaran(
                buatID(), "Bensin Motor", 50000,
                LocalDate.of(2025, 5, 3), transport, "Cash", true));

        daftarTransaksi.add(new Pemasukan(
                buatID(), "Proyek Website", 1500000,
                LocalDate.of(2025, 5, 5), freelance, "Freelance"));

        daftarTransaksi.add(new Pengeluaran(
                buatID(), "Beli Baju", 200000,
                LocalDate.of(2025, 5, 6), cariKategoriById("KAT006"), "Transfer", false));
    }

    private String buatID() {
        return String.format("TRX%04d", counterID++);
    }

    // ===== CREATE =====
    public void tambahPemasukan(String deskripsi, double jumlah, LocalDate tanggal,
                                Kategori kategori, String sumber) {
        Pemasukan p = new Pemasukan(buatID(), deskripsi, jumlah, tanggal, kategori, sumber);
        daftarTransaksi.add(p);
    }

    public void tambahPengeluaran(String deskripsi, double jumlah, LocalDate tanggal,
                                  Kategori kategori, String metode, boolean isPenting) {
        Pengeluaran p = new Pengeluaran(buatID(), deskripsi, jumlah, tanggal, kategori, metode, isPenting);
        daftarTransaksi.add(p);
    }

    // ===== READ =====
    public List<Transaksi> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    public List<Transaksi> getDaftarPemasukan() {
        List<Transaksi> hasil = new ArrayList<>();
        for (Transaksi t : daftarTransaksi) {
            if (t instanceof Pemasukan) hasil.add(t);
        }
        return hasil;
    }

    public List<Transaksi> getDaftarPengeluaran() {
        List<Transaksi> hasil = new ArrayList<>();
        for (Transaksi t : daftarTransaksi) {
            if (t instanceof Pengeluaran) hasil.add(t);
        }
        return hasil;
    }

    // ===== UPDATE =====
    public boolean updateTransaksi(String idTransaksi, String deskripsi, double jumlah) {
        Transaksi target = cariById(idTransaksi);
        if (target == null) return false;
        if (!deskripsi.isEmpty()) target.setDeskripsi(deskripsi);
        if (jumlah > 0) target.setJumlah(jumlah);
        return true;
    }

    // ===== DELETE =====
    public boolean hapusTransaksi(String idTransaksi) {
        Transaksi target = cariById(idTransaksi);
        if (target == null) return false;
        daftarTransaksi.remove(target);
        return true;
    }

    // ===== OVERLOADING - Modul 5 (Polymorphism) =====
    // Overloading #1: cari berdasarkan keyword deskripsi
    public List<Transaksi> cariTransaksi(String keyword) {
        List<Transaksi> hasil = new ArrayList<>();
        String kata = keyword.toLowerCase();
        for (Transaksi t : daftarTransaksi) {
            if (t.getDeskripsi().toLowerCase().contains(kata) ||
                    t.getIdTransaksi().toLowerCase().contains(kata)) {
                hasil.add(t);
            }
        }
        return hasil;
    }

    // Overloading #2: cari berdasarkan jenis (PEMASUKAN/PENGELUARAN)
    public List<Transaksi> cariTransaksi(boolean isPemasukan) {
        return isPemasukan ? getDaftarPemasukan() : getDaftarPengeluaran();
    }

    // Overloading #3: cari berdasarkan rentang tanggal
    public List<Transaksi> cariTransaksi(LocalDate dari, LocalDate sampai) {
        List<Transaksi> hasil = new ArrayList<>();
        for (Transaksi t : daftarTransaksi) {
            if (!t.getTanggal().isBefore(dari) && !t.getTanggal().isAfter(sampai)) {
                hasil.add(t);
            }
        }
        return hasil;
    }

    // ===== KALKULASI SALDO =====
    public double getTotalPemasukan() {
        double total = 0;
        for (Transaksi t : daftarTransaksi) {
            if (t instanceof Pemasukan) total += t.getJumlah();
        }
        return total;
    }

    public double getTotalPengeluaran() {
        double total = 0;
        for (Transaksi t : daftarTransaksi) {
            if (t instanceof Pengeluaran) total += t.getJumlah();
        }
        return total;
    }

    public double getSaldo() {
        return getTotalPemasukan() - getTotalPengeluaran();
    }

    // ===== MAP - Modul 7 Collection =====
    // Mengelompokkan total pengeluaran per kategori menggunakan HashMap
    public Map<String, Double> getTotalPerKategori() {
        Map<String, Double> hasilMap = new HashMap<>();
        for (Transaksi t : daftarTransaksi) {
            if (t.getKategori() != null) {
                String namaKat = t.getKategori().getNamaKategori();
                double jumlahSaatIni = hasilMap.getOrDefault(namaKat, 0.0);
                hasilMap.put(namaKat, jumlahSaatIni + t.getJumlah());
            }
        }
        return hasilMap;
    }

    // Mengelompokkan daftar transaksi per kategori
    public Map<String, List<Transaksi>> getTransaksiPerKategori() {
        Map<String, List<Transaksi>> hasilMap = new HashMap<>();
        for (Transaksi t : daftarTransaksi) {
            String namaKat = (t.getKategori() != null) ?
                    t.getKategori().getNamaKategori() : "Tanpa Kategori";
            if (!hasilMap.containsKey(namaKat)) {
                hasilMap.put(namaKat, new ArrayList<>());
            }
            hasilMap.get(namaKat).add(t);
        }
        return hasilMap;
    }

    // ===== HELPER KATEGORI =====
    public List<Kategori> getDaftarKategori() { return daftarKategori; }

    public List<Kategori> getKategoriPemasukan() {
        List<Kategori> hasil = new ArrayList<>();
        for (Kategori k : daftarKategori) {
            if ("PEMASUKAN".equals(k.getJenisKategori())) hasil.add(k);
        }
        return hasil;
    }

    public List<Kategori> getKategoriPengeluaran() {
        List<Kategori> hasil = new ArrayList<>();
        for (Kategori k : daftarKategori) {
            if ("PENGELUARAN".equals(k.getJenisKategori())) hasil.add(k);
        }
        return hasil;
    }

    public Transaksi cariById(String id) {
        for (Transaksi t : daftarTransaksi) {
            if (t.getIdTransaksi().equalsIgnoreCase(id)) return t;
        }
        return null;
    }

    public Kategori cariKategoriById(String id) {
        for (Kategori k : daftarKategori) {
            if (k.getIdKategori().equalsIgnoreCase(id)) return k;
        }
        return null;
    }
}
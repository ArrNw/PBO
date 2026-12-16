/**
 * Entry point aplikasi Rental PlayStation.
 * Mendemonstrasikan 3 alur bisnis utama + polymorphism.
 */
public class Main {
    public static void main(String[] args) {
        RentalManager manager = new RentalManager("PlayZone Rental PS");

        // ===== Data awal: Unit (polymorphism lewat tipe UnitKonsol) =====
        UnitKonsol[] seedUnit = {
            new KonsolReguler("RG01", "PS4 Reguler 1", 10000),
            new KonsolReguler("RG02", "PS5 Reguler 2", 15000),
            new KonsolVIP("VP01", "PS5 VIP Room A", 25000, "Teh manis"),
            new KonsolVIP("VP02", "PS5 VIP Room B", 30000, "Soft drink"),
            new PaketRentalRumah("RH01", "Paket PS4 Rumah", 100000, 2, false, 15000),
            new PaketRentalRumah("RH02", "Paket PS5 + TV Rumah", 250000, 2, true, 20000)
        };
        for (UnitKonsol unit : seedUnit) {
            manager.tambahUnit(unit);
        }

        // ===== Pelanggan =====
        Pelanggan p1 = new Pelanggan("PL01", "Andi", "081234567890", true);
        Pelanggan p2 = new Pelanggan("PL02", "Budi", "082233445566", false);
        Pelanggan p3 = new Pelanggan("PL03", "Citra", "08999888777", true);
        manager.tambahPelanggan(p1);
        manager.tambahPelanggan(p2);
        manager.tambahPelanggan(p3);

        // ===== Menu FnB =====
        manager.tambahMenu(new MenuMakanan("MN01", "Indomie Goreng", 10000, "Makanan"));
        manager.tambahMenu(new MenuMakanan("MN02", "Nasi Goreng", 15000, "Makanan"));
        manager.tambahMenu(new MenuMakanan("MN03", "Es Teh", 5000, "Minuman"));
        manager.tambahMenu(new MenuMakanan("MN04", "Kopi", 8000, "Minuman"));
        manager.tambahMenu(new MenuMakanan("MN05", "Keripik", 7000, "Snack"));

        System.out.println("========================================");
        System.out.println("   " + manager.getNamaRental().toUpperCase());
        System.out.println("========================================\n");

        manager.tampilkanSemuaUnit();
        System.out.println();
        manager.tampilkanMenuFnb();
        System.out.println();

        // ============================================================
        // ALUR 1: Sewa konsol reguler + pesan FnB + bayar tunai
        // ============================================================
        System.out.println(">>> ALUR 1: Sewa Reguler + FnB (Tunai)");
        UnitKonsol unitReguler = manager.cariUnitById("RG01");
        Transaksi trx1 = manager.buatTransaksi(p2, unitReguler, 3);
        manager.tambahPesananFnb(trx1, "MN01", 2); // Indomie x2
        manager.tambahPesananFnb(trx1, "MN03", 2); // Es Teh x2
        MetodePembayaran bayarTunai = new PembayaranTunai(60000);
        manager.selesaikanTransaksi(trx1, bayarTunai);
        trx1.cetakStruk();
        System.out.println();

        // ============================================================
        // ALUR 2: Sewa VIP member + diskon + bayar QRIS
        // ============================================================
        System.out.println(">>> ALUR 2: Sewa VIP Member + Diskon (QRIS)");
        UnitKonsol unitVip = manager.cariUnitById("VP01");
        Transaksi trx2 = manager.buatTransaksi(p1, unitVip, 2);
        manager.tambahPesananFnb(trx2, "MN02", 1); // Nasi Goreng
        manager.tambahPesananFnb(trx2, "MN04", 1); // Kopi
        MetodePembayaran bayarQris = new PembayaranQRIS("QRIS-77881");
        manager.selesaikanTransaksi(trx2, bayarQris);
        trx2.cetakStruk();
        System.out.println();

        // ============================================================
        // ALUR 3: Paket rental rumah >= 3 hari + diskon 15%
        // ============================================================
        System.out.println(">>> ALUR 3: Paket Rental Rumah 3 Hari (QRIS)");
        UnitKonsol paketRumah = manager.cariUnitById("RH02");
        Transaksi trx3 = manager.buatTransaksi(p3, paketRumah, 3);
        MetodePembayaran bayarQris2 = new PembayaranQRIS("QRIS-99002");
        manager.selesaikanTransaksi(trx3, bayarQris2);
        trx3.cetakStruk();
        System.out.println();

        // Demonstrasi polymorphism: loop UnitKonsol memanggil method override
        System.out.println(">>> DEMO POLYMORPHISM (hitungBiaya 2 jam/hari)");
        for (UnitKonsol unit : manager.getDaftarUnit()) {
            System.out.printf("  %s -> biaya: Rp%,.0f | %s%n",
                    unit.getNama(), unit.hitungBiaya(2), unit.getFasilitas());
        }
        System.out.println();

        manager.tampilkanRiwayatTransaksi();
        System.out.printf("%nTotal pendapatan: Rp%,.0f%n", manager.hitungTotalPendapatan());

        // Kembalikan satu unit
        System.out.println();
        manager.kembalikanUnit("RG01");
        manager.tampilkanSemuaUnit();
    }
}

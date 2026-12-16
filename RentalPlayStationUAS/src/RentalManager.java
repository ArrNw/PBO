import java.util.ArrayList;
import java.util.List;

/**
 * Pengelola utama seluruh operasional PlayZone Rental PS.
 */
public class RentalManager {
    private String namaRental;
    private List<UnitKonsol> daftarUnit;
    private List<Pelanggan> daftarPelanggan;
    private List<MenuMakanan> daftarMenu;
    private List<Transaksi> riwayatTransaksi;
    private int counterTransaksi;

    public RentalManager(String namaRental) {
        this.namaRental = namaRental;
        this.daftarUnit = new ArrayList<>();
        this.daftarPelanggan = new ArrayList<>();
        this.daftarMenu = new ArrayList<>();
        this.riwayatTransaksi = new ArrayList<>();
        this.counterTransaksi = 1;
    }

    public String getNamaRental() {
        return namaRental;
    }

    public List<UnitKonsol> getDaftarUnit() {
        return daftarUnit;
    }

    public void tambahUnit(UnitKonsol unit) {
        daftarUnit.add(unit);
    }

    public void tambahPelanggan(Pelanggan p) {
        daftarPelanggan.add(p);
    }

    public void tambahMenu(MenuMakanan m) {
        daftarMenu.add(m);
    }

    public UnitKonsol cariUnitById(String id) {
        for (UnitKonsol u : daftarUnit) {
            if (u.getIdUnit().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    public MenuMakanan cariMenuById(String id) {
        for (MenuMakanan m : daftarMenu) {
            if (m.getIdMenu().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    public Transaksi buatTransaksi(Pelanggan p, UnitKonsol u, int durasi) {
        if (p == null || u == null || !u.isTersedia() || durasi <= 0) {
            System.out.println("Gagal membuat transaksi: unit tidak tersedia atau input tidak valid.");
            return null;
        }
        String idTrx = String.format("TRX-%03d", counterTransaksi++);
        Transaksi trx = new Transaksi(idTrx, p, u, durasi);
        riwayatTransaksi.add(trx);
        return trx;
    }

    public void tambahPesananFnb(Transaksi trx, String idMenu, int qty) {
        if (trx == null || trx.isLunas()) {
            return;
        }
        MenuMakanan menu = cariMenuById(idMenu);
        if (menu != null) {
            trx.tambahPesananFnb(menu, qty);
        }
    }

    public boolean selesaikanTransaksi(Transaksi trx, MetodePembayaran metode) {
        if (trx == null) {
            return false;
        }
        return trx.prosesPembayaran(metode);
    }

    public void kembalikanUnit(String idUnit) {
        UnitKonsol u = cariUnitById(idUnit);
        if (u != null) {
            u.setTersedia(true);
            System.out.printf("Unit [%s] %s telah dikembalikan dan tersedia kembali.%n",
                    u.getIdUnit(), u.getNama());
        }
    }

    public double hitungTotalPendapatan() {
        double total = 0;
        for (Transaksi t : riwayatTransaksi) {
            if (t.isLunas()) {
                total += t.hitungTotal();
            }
        }
        return total;
    }

    public void tampilkanSemuaUnit() {
        System.out.println("=== DAFTAR UNIT KONSOL ===");
        for (UnitKonsol u : daftarUnit) {
            System.out.println("  " + u);
        }
    }

    public void tampilkanMenuFnb() {
        System.out.println("=== DAFTAR MENU FNB ===");
        for (MenuMakanan m : daftarMenu) {
            System.out.println("  " + m);
        }
    }

    public void tampilkanRiwayatTransaksi() {
        System.out.println("=== RIWAYAT TRANSAKSI ===");
        for (Transaksi t : riwayatTransaksi) {
            System.out.printf("  [%s] %s | %s | Total: Rp%,.0f | %s%n",
                    t.getIdTransaksi(), t.getPelanggan().getNama(),
                    t.getUnitKonsol().getNama(), t.hitungTotal(),
                    t.isLunas() ? "LUNAS" : "BELUM LUNAS");
        }
    }
}

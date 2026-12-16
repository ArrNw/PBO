import java.util.ArrayList;
import java.util.List;

/**
 * Transaksi penyewaan konsol dan pemesanan FnB.
 * Composition: daftarPesananFnb diciptakan dan dimiliki penuh oleh Transaksi.
 * Aggregation: mereferensikan Pelanggan dan UnitKonsol.
 * Dependency: menggunakan MetodePembayaran dan Diskonable.
 */
public class Transaksi {
    private String idTransaksi;
    private Pelanggan pelanggan;
    private UnitKonsol unitKonsol;
    private int durasi;
    private List<ItemPesananFNB> daftarPesananFnb;
    private boolean lunas;
    private String metodeBayar;

    public Transaksi(String idTransaksi, Pelanggan pelanggan, UnitKonsol unitKonsol, int durasi) {
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.unitKonsol = unitKonsol;
        this.durasi = durasi;
        this.daftarPesananFnb = new ArrayList<>();
        this.lunas = false;
        this.metodeBayar = "-";
        this.unitKonsol.setTersedia(false);
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public UnitKonsol getUnitKonsol() {
        return unitKonsol;
    }

    public int getDurasi() {
        return durasi;
    }

    public boolean isLunas() {
        return lunas;
    }

    public void tambahPesananFnb(MenuMakanan menu, int jumlah) {
        if (menu != null && jumlah > 0) {
            this.daftarPesananFnb.add(new ItemPesananFNB(menu, jumlah));
        }
    }

    public double hitungBiayaSewa() {
        return unitKonsol.hitungBiaya(durasi);
    }

    public double hitungTotalFnb() {
        double totalFnb = 0;
        for (ItemPesananFNB item : daftarPesananFnb) {
            totalFnb += item.hitungSubtotal();
        }
        return totalFnb;
    }

    public double hitungDiskon() {
        double subtotal = hitungBiayaSewa() + hitungTotalFnb();
        if (unitKonsol instanceof Diskonable) {
            if (unitKonsol instanceof PaketRentalRumah && durasi < 3) {
                return 0;
            }
            if (unitKonsol instanceof KonsolVIP && !pelanggan.isMember()) {
                return 0;
            }
            return ((Diskonable) unitKonsol).hitungDiskon(subtotal);
        }
        return 0;
    }

    public double hitungTotal() {
        return (hitungBiayaSewa() + hitungTotalFnb()) - hitungDiskon();
    }

    public boolean prosesPembayaran(MetodePembayaran metode) {
        if (lunas || metode == null) {
            return false;
        }
        double total = hitungTotal();
        if (metode.bayar(total)) {
            this.lunas = true;
            this.metodeBayar = metode.getNamaMetode();
            return true;
        }
        return false;
    }

    public void cetakStruk() {
        String satuan = (unitKonsol instanceof PaketRentalRumah) ? "hari" : "jam";
        System.out.println("----------------------------------------");
        System.out.printf("STRUK TRANSAKSI [%s]%n", idTransaksi);
        System.out.printf("Pelanggan : %s%n", pelanggan);
        System.out.printf("Unit      : %s (%s)%n", unitKonsol.getNama(), unitKonsol.getKategori());
        System.out.printf("Durasi    : %d %s -> Rp%,.0f%n", durasi, satuan, hitungBiayaSewa());
        if (!daftarPesananFnb.isEmpty()) {
            System.out.println("Pesanan FnB:");
            for (ItemPesananFNB item : daftarPesananFnb) {
                System.out.println("  - " + item);
            }
        }
        double diskon = hitungDiskon();
        if (diskon > 0 && unitKonsol instanceof Diskonable) {
            System.out.printf("Diskon    : -Rp%,.0f (%s)%n",
                    diskon, ((Diskonable) unitKonsol).getInfoDiskon());
        }
        System.out.printf("TOTAL     : Rp%,.0f%n", hitungTotal());
        System.out.printf("Status    : %s (%s)%n", lunas ? "LUNAS" : "BELUM LUNAS", metodeBayar);
        System.out.println("----------------------------------------");
    }
}

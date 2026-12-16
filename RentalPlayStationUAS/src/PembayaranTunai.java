/**
 * Pembayaran menggunakan uang tunai.
 */
public class PembayaranTunai implements MetodePembayaran {
    private double uangDibayar;
    private double kembalian;

    public PembayaranTunai(double uangDibayar) {
        this.uangDibayar = uangDibayar;
        this.kembalian = 0;
    }

    public double getUangDibayar() {
        return uangDibayar;
    }

    public double getKembalian() {
        return kembalian;
    }

    @Override
    public boolean bayar(double total) {
        if (uangDibayar >= total) {
            this.kembalian = uangDibayar - total;
            System.out.printf("  [Tunai] Pembayaran Rp%,.0f berhasil (Kembalian: Rp%,.0f)%n",
                    total, kembalian);
            return true;
        }
        System.out.printf("  [Tunai] Pembayaran gagal: uang kurang Rp%,.0f%n", (total - uangDibayar));
        return false;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }
}

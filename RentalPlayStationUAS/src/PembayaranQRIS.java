/**
 * Pembayaran menggunakan QRIS.
 */
public class PembayaranQRIS implements MetodePembayaran {
    private String idTransaksiQris;
    private boolean sudahScan;

    public PembayaranQRIS(String idTransaksiQris) {
        this.idTransaksiQris = idTransaksiQris;
        this.sudahScan = false;
    }

    public String getIdTransaksiQris() {
        return idTransaksiQris;
    }

    public void konfirmasiScan() {
        this.sudahScan = true;
    }

    public boolean isSudahScan() {
        return sudahScan;
    }

    @Override
    public boolean bayar(double total) {
        // Simulasi: anggap berhasil setelah dikonfirmasi scan
        if (!sudahScan) {
            konfirmasiScan();
        }
        System.out.printf("  [QRIS] Pembayaran Rp%,.0f berhasil (Ref: %s)%n",
                total, idTransaksiQris);
        return true;
    }

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }
}

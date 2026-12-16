/**
 * Interface untuk metode pembayaran transaksi rental.
 */
public interface MetodePembayaran {
    /**
     * Memproses pembayaran sejumlah total.
     * @param total jumlah yang harus dibayar
     * @return true jika pembayaran berhasil
     */
    boolean bayar(double total);

    /**
     * Nama metode pembayaran untuk ditampilkan di struk.
     */
    String getNamaMetode();
}

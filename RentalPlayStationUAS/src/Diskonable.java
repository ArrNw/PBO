/**
 * Interface untuk objek yang dapat memberikan diskon.
 */
public interface Diskonable {
    /**
     * Menghitung nominal diskon berdasarkan total sebelum diskon.
     * @param totalSebelumDiskon total harga sebelum diskon
     * @return nominal diskon (bukan persentase)
     */
    double hitungDiskon(double totalSebelumDiskon);

    /**
     * Mengembalikan deskripsi aturan diskon.
     */
    String getInfoDiskon();
}

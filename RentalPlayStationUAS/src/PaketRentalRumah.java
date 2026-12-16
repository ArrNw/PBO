/**
 * Paket sewa konsol dibawa pulang ke rumah (dihitung per hari).
 */
public class PaketRentalRumah extends UnitKonsol implements Diskonable {
    private static final double PERSEN_DISKON_3HARI = 0.15;
    private int jumlahStick;
    private boolean termasukTv;
    private double biayaAntar;

    public PaketRentalRumah(String idUnit, String nama, double hargaPerHari,
                           int jumlahStick, boolean termasukTv, double biayaAntar) {
        // hargaPerJam di parent dipakai sebagai harga per hari untuk paket rumah
        super(idUnit, nama, hargaPerHari);
        this.jumlahStick = jumlahStick;
        this.termasukTv = termasukTv;
        this.biayaAntar = biayaAntar;
    }

    public int getJumlahStick() {
        return jumlahStick;
    }

    public boolean isTermasukTv() {
        return termasukTv;
    }

    public double getBiayaAntar() {
        return biayaAntar;
    }

    /**
     * Parameter jam di sini diartikan sebagai jumlah hari sewa.
     */
    @Override
    public double hitungBiaya(int hari) {
        if (hari <= 0) {
            return 0;
        }
        double subtotal = getHargaPerJam() * hari;
        if (termasukTv) {
            subtotal += 25000 * hari;
        }
        return subtotal + biayaAntar;
    }

    @Override
    public double hitungDiskon(double totalSebelumDiskon) {
        return totalSebelumDiskon * PERSEN_DISKON_3HARI;
    }

    @Override
    public String getInfoDiskon() {
        return "Diskon paket rumah 15% (sewa >= 3 hari)";
    }

    @Override
    public String getFasilitas() {
        return String.format("%d Stick, HDMI, Game pilihan%s, Antar-jemput",
                jumlahStick, termasukTv ? ", TV 32 inch" : "");
    }

    @Override
    public String getKategori() {
        return "Rental Rumah";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Rp%,.0f/hari - %s",
                getIdUnit(), getNama(), getKategori(), getHargaPerJam(),
                isTersedia() ? "Tersedia" : "Disewa");
    }
}

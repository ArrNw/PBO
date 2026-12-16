/**
 * Abstract class sebagai kerangka dasar seluruh unit konsol PlayStation.
 */
public abstract class UnitKonsol {
    private String idUnit;
    private String nama;
    private double hargaPerJam;
    private boolean tersedia;

    public UnitKonsol(String idUnit, String nama, double hargaPerJam) {
        this.idUnit = idUnit;
        this.nama = nama;
        this.hargaPerJam = hargaPerJam;
        this.tersedia = true;
    }

    public String getIdUnit() {
        return idUnit;
    }

    public String getNama() {
        return nama;
    }

    public double getHargaPerJam() {
        return hargaPerJam;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public abstract double hitungBiaya(int durasi);

    public abstract String getFasilitas();

    public abstract String getKategori();

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Rp%,.0f/jam - %s",
                idUnit, nama, getKategori(), hargaPerJam,
                tersedia ? "Tersedia" : "Disewa");
    }
}

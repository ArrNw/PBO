/**
 * Unit konsol VIP dengan fasilitas premium dan diskon member.
 */
public class KonsolVIP extends UnitKonsol implements Diskonable {
    private static final double PERSEN_DISKON = 0.10; // 10%
    private String bonusMinuman;

    public KonsolVIP(String idUnit, String nama, double hargaPerJam, String bonusMinuman) {
        super(idUnit, nama, hargaPerJam);
        this.bonusMinuman = bonusMinuman;
    }

    public String getBonusMinuman() {
        return bonusMinuman;
    }

    @Override
    public double hitungBiaya(int jam) {
        if (jam <= 0) {
            return 0;
        }
        // VIP: tarif per jam + biaya room Rp5.000
        return (getHargaPerJam() * jam) + 5000;
    }

    @Override
    public double hitungDiskon(double totalSebelumDiskon) {
        return totalSebelumDiskon * PERSEN_DISKON;
    }

    @Override
    public String getInfoDiskon() {
        return "Diskon VIP 10%";
    }

    @Override
    public String getFasilitas() {
        return "TV 55 inch, AC, Sofa, 2 Stick wireless, Bonus: " + bonusMinuman;
    }

    @Override
    public String getKategori() {
        return "VIP";
    }
}

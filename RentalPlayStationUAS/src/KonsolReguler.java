/**
 * Unit konsol reguler di tempat rental (tanpa fasilitas premium).
 */
public class KonsolReguler extends UnitKonsol {

    public KonsolReguler(String idUnit, String nama, double hargaPerJam) {
        super(idUnit, nama, hargaPerJam);
    }

    @Override
    public double hitungBiaya(int jam) {
        if (jam <= 0) {
            return 0;
        }
        // Reguler: tarif flat per jam, promo 5 jam bayar 4
        if (jam >= 5) {
            return getHargaPerJam() * (jam - 1);
        }
        return getHargaPerJam() * jam;
    }

    @Override
    public String getFasilitas() {
        return "TV 32 inch, 2 Stick, Kursi standar";
    }

    @Override
    public String getKategori() {
        return "Reguler";
    }
}

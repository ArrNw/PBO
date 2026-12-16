/**
 * Item menu makanan/minuman (FnB) di rental.
 */
public class MenuMakanan {
    private String idMenu;
    private String nama;
    private double harga;
    private String kategori; // Makanan / Minuman / Snack

    public MenuMakanan(String idMenu, String nama, double harga, String kategori) {
        this.idMenu = idMenu;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getIdMenu() {
        return idMenu;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Rp%,.0f", idMenu, nama, kategori, harga);
    }
}

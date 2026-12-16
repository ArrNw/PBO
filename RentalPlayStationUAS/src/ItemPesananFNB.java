/**
 * Baris pesanan makanan/minuman dalam suatu transaksi.
 * Aggregation: mereferensikan MenuMakanan.
 */
public class ItemPesananFNB {
    private MenuMakanan menu;
    private int jumlah;

    public ItemPesananFNB(MenuMakanan menu, int jumlah) {
        this.menu = menu;
        this.jumlah = Math.max(1, jumlah);
    }

    public MenuMakanan getMenu() {
        return menu;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        }
    }

    public double hitungSubtotal() {
        return menu.getHarga() * jumlah;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = Rp%,.0f",
                menu.getNama(), jumlah, hitungSubtotal());
    }
}

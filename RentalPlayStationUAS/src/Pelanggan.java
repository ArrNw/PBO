/**
 * Data pelanggan rental PlayStation.
 */
public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String noHp;
    private boolean member;

    public Pelanggan(String idPelanggan, String nama, String noHp, boolean member) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.noHp = noHp;
        this.member = member;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public boolean isMember() {
        return member;
    }

    public void setMember(boolean member) {
        this.member = member;
    }

    public void setNoHp(String noHp) {
        if (noHp != null && !noHp.isEmpty()) {
            this.noHp = noHp;
        }
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)%s",
                idPelanggan, nama, noHp, member ? " [Member]" : "");
    }
}

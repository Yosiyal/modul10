package modul10_tugas;

public class Handphone extends Barang {
    private String warna;

    public Handphone(String id, String nama, int harga, int stok, String warna) {
        super(id, nama, harga, stok);
        this.warna = warna;
    }

    public String getWarna() {
        return warna;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("ID\t: " + id);
        System.out.println("Nama\t: " + nama + " " + warna);
        System.out.println("Stok\t: " + stok);
        System.out.println("Harga\t: " + harga);
    }
}

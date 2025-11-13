package modul10_tugas;

public class Order {
    private String id;
    private Barang barang;
    private int jumlah;
    private int total;

    public Order(String id, Barang barang, int jumlah) {
        this.id = id;
        this.barang = barang;
        this.jumlah = jumlah;

        if (barang instanceof Voucher) {
            Voucher v = (Voucher) barang; // downcasting
            total = v.getHargaFinal() * jumlah;
        } else {
            total = barang.getHarga() * jumlah;
        }
    }

    public void tampilkanOrder() {
        System.out.println("ID\t: " + id);
        System.out.println("Nama\t: " + barang.getNama());
        System.out.println("Jumlah\t: " + jumlah);
        System.out.println("Total\t: " + total);
        System.out.println("---------------------------------------------");
    }
}

package modul10_tugas;

public class Voucher extends Barang {
    private int nominal;
    private double ppn;

    public Voucher(String id, String nama, int harga, int stok, int nominal, double ppn) {
        super(id, nama, harga, stok);
        this.nominal = nominal;
        this.ppn = ppn;
    }

    public int getNominal() {
        return nominal;
    }

    public double getPpn() {
        return ppn;
    }

    public int getHargaFinal() {
        return (int) Math.round(harga + (harga * ppn));
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("ID\t: " + id);
        System.out.println("Nama\t: " + nama);
        System.out.println("Nominal\t: " + nominal);
        System.out.println("Stok\t: " + stok);
        System.out.println("Harga\t: " + getHargaFinal());
    }
}

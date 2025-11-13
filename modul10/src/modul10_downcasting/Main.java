package modul10_downcasting;

public class Main {
    public static void main(String[] args) {
        Pekerja pekerja = new CEO(); // Upcasting
        pekerja.tanyaIdentitas();

        // Downcasting ke tipe CEO
        CEO ceo = (CEO) pekerja;
        ceo.tanyaIdentitas();

        // Downcasting dengan objek berbeda
        pekerja = new Karyawan();
        pekerja.tanyaIdentitas();

        Karyawan karyawan = (Karyawan) pekerja;
        karyawan.tanyaIdentitas();
    }
}

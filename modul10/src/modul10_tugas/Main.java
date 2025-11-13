package modul10_tugas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Barang[] daftarBarang = new Barang[100];
        Order[] daftarOrder = new Order[100];
        int jmlBarang = 0;
        int jmlOrder = 0;

        boolean running = true;
        while (running) {
            System.out.println("-----------Menu Toko Voucher & HP-----------");
            System.out.println("1. Pesan Barang");
            System.out.println("2. Lihat Pesanan");
            System.out.println("3. Barang Baru");
            System.out.println("0. Keluar");
            System.out.print("Pilihan : ");
            int pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1:
                    if (jmlBarang == 0) {
                        System.out.println("Belum ada barang di toko!");
                        break;
                    }

                    System.out.println("\nDaftar Barang Toko Voucher & HP");
                    for (int i = 0; i < jmlBarang; i++) {
                        daftarBarang[i].tampilkanInfo();
                        System.out.println("---------------------------------------------");
                    }

                    System.out.print("Ketik 0 untuk batal\nPesan Barang (ID) : ");
                    String idPesan = sc.nextLine();
                    if (idPesan.equals("0")) break;

                    Barang barangDipilih = null;
                    for (int i = 0; i < jmlBarang; i++) {
                        if (daftarBarang[i].getId().equalsIgnoreCase(idPesan)) {
                            barangDipilih = daftarBarang[i];
                            break;
                        }
                    }

                    if (barangDipilih == null) {
                        System.out.println("Barang tidak ditemukan");
                        break;
                    }

                    System.out.print("Masukkan Jumlah : ");
                    int jumlah = sc.nextInt();

                    if (jumlah <= 0 || jumlah > barangDipilih.getStok()) {
                        System.out.println("Jumlah Barang Tidak Sesuai Stok");
                        break;
                    }

                    int totalHarga;
                    if (barangDipilih instanceof Voucher) {
                        Voucher v = (Voucher) barangDipilih;
                        totalHarga = v.getHargaFinal() * jumlah;
                    } else {
                        totalHarga = barangDipilih.getHarga() * jumlah;
                    }

                    System.out.println(jumlah + " @ " + barangDipilih.getNama() +
                                       " dengan total harga " + totalHarga);
                    System.out.print("Masukkan jumlah uang : ");
                    int uang = sc.nextInt();

                    if (uang < totalHarga) {
                        System.out.println("Jumlah uang tidak mencukupi");
                        break;
                    }

                    barangDipilih.kurangiStok(jumlah);
                    daftarOrder[jmlOrder++] = new Order("O" + barangDipilih.getId() + "-" + jmlOrder, barangDipilih, jumlah);
                    System.out.println("Berhasil dipesan\n");
                    break;

                case 2:
                    System.out.println("Daftar Pesanan Toko Multiguna");
                    if (jmlOrder == 0) {
                        System.out.println("Belum ada pesanan.");
                    } else {
                        for (int i = 0; i < jmlOrder; i++) {
                            daftarOrder[i].tampilkanOrder();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Voucher / Handphone (V/H): ");
                    String tipe = sc.nextLine();

                    if (tipe.equalsIgnoreCase("h")) {
                        System.out.print("Nama : ");
                        String nama = sc.nextLine();
                        System.out.print("Harga : ");
                        int harga = sc.nextInt();
                        System.out.print("Stok : ");
                        int stok = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Warna : ");
                        String warna = sc.nextLine();

                        daftarBarang[jmlBarang++] = new Handphone("H0" + jmlBarang, nama, harga, stok, warna);
                        System.out.println("Handphone telah berhasil diinput\n");

                    } else if (tipe.equalsIgnoreCase("v")) {
                        System.out.print("Nama : ");
                        String nama = sc.nextLine();
                        System.out.print("Harga : ");
                        int harga = sc.nextInt();
                        System.out.print("Stok : ");
                        int stok = sc.nextInt();
                        System.out.print("Nominal : ");
                        int nominal = sc.nextInt();
                        System.out.print("PPN : ");
                        double ppn = sc.nextDouble();

                        daftarBarang[jmlBarang++] = new Voucher("V0" + jmlBarang, nama, harga, stok, nominal, ppn);
                        System.out.println("Voucher telah berhasil diinput\n");

                    } else {
                        System.out.println("Pilihan tidak valid.\n");
                    }
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid!\n");
                    break;
            }
        }

        sc.close();
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DLLPembeli antrian = new DLLPembeli();
        DLLPesanan daftarPesanan = new DLLPesanan();

        int pilih;

        do {
            System.out.println("=============================");
            System.out.println("SISTEM ANTRIAN ROYAL DELISH");
            System.out.println("=============================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Nama Pembeli  : ");
                    String nama = sc.nextLine();

                    System.out.print("No HP         : ");
                    String hp = sc.nextLine();

                    antrian.tambahAntrian(nama, hp);

                    break;

                case 2:

                    antrian.cetakAntrian();

                    break;

                case 3:

                    Pembeli22 p = antrian.hapusAntrian();

                    if (p != null) {

                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nama Pesanan : ");
                        String namaPesanan = sc.nextLine();

                        System.out.print("Harga : ");
                        int harga = sc.nextInt();

                        Pesanan22 pesanan = new Pesanan22(
                                kode,
                                namaPesanan,
                                harga);

                        daftarPesanan.tambahPesanan(pesanan);

                        System.out.println(
                                p.namaPembeli
                                + " telah memesan "
                                + namaPesanan);
                    }

                    break;

                case 4:

                    daftarPesanan.tampilPesanan();

                    break;

                case 0:

                    System.out.println("Program selesai");

                    break;

                default:

                    System.out.println("Menu tidak tersedia");
            }

        } while (pilih != 0);
    }
}
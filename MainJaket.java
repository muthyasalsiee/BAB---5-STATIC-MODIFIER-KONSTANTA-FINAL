package bab5;

import java.util.Scanner;

public class MainJaket {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Jaket j = new Jaket();

        System.out.println("==== BARANG ====");
        System.out.println("1.Beli jaket A Rp.100000");
        System.out.println("2.Beli jaket B Rp.120000");
        System.out.println("3.Beli jaket C Rp.175000");
        System.out.println("Input Pilih! :");

        int pilihan = input.nextInt();

        if (pilihan == 1) {
            System.out.println("Masukkan Jumlah Jaket:");
            int jumlah = input.nextInt();

            int total = j.beliA(jumlah);
            System.out.println("Total Harga :Rp." +total );
        }
        else if (pilihan == 2) {
            System.out.println("Masukkan Jumlah Jaket:");
            int jumlah = input.nextInt();

            int total = j.beliB(jumlah);
            System.out.println("Total Harga :Rp." +total );
        }
        else if (pilihan == 3) {
            System.out.println("Masukkan jumlah Jaket:s");
            int jumlah = input.nextInt();

            int total = j.beliC(jumlah);
            System.out.println("Total Harga :Rp." +total );
        }

        else {

            System.out.println("Pilihan Tidak Tersedia");
        }

        input.close();

    }
    
}

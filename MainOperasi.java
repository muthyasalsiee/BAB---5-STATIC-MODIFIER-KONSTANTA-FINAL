package bab5;

import java.util.Scanner;

public class MainOperasi {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Operasi h = new Operasi();

        //penjumlahan 
        System.out.println("==== PENJUMLAHAN ====");
        System.out.println("Masukkan angka ke - 1");
        int a = in.nextInt();
        System.out.println("Masukkan nilai ke - 2");
        int b = in.nextInt();
        System.out.println("Hasil penjumlahan = " + Operasi.penjumlahan(a, b));

        //pengurangan
        System.out.println("\n==== PENGURANGAN ====");
        System.out.println("Masukkan angka ke - 1");
        int c = in.nextInt();
        System.out.println("Masukkan angka ke - 2");
        int d = in.nextInt();
        System.out.println("Hasil pengurangan = " + Operasi.pengurangan(c, d));

        //perkalian
        System.out.println("\n==== PERKALIAN ====");
        System.out.println("Masukkan angka ke - 1");
        int e = in.nextInt();
        System.out.println("Masukkan angka ke - 2");
        int f = in.nextInt();
        System.out.println("Hasil perkalian = " + Operasi.perkalian(e, f));

        //pembagian
        System.out.println("\n==== PEMBAGIAN ====");
        System.out.println("Masukkan angka ke - 1");
        int g = in.nextInt();
        System.out.println("Masukkan angka ke - 2");
        int z = in.nextInt();
        System.out.println("Hasil pembagian = " + Operasi.pembagian(g, z));

        //sederhanakan pecahan
        System.out.println("\n==== SEDERHANAKAN ====");
        System.out.println("Masukkan angka pembilang");
        int pembilang = in.nextInt();
        System.out.println("Masukkan angka penyebut");
        int penyebut = in.nextInt();
        h.sederhana(pembilang, penyebut);

    }
}

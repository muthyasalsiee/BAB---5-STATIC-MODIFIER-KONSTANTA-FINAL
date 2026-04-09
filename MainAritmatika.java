package bab5;

import java.util.Scanner;

public class MainAritmatika {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nilai 1 : ");
        int nil1 = in.nextInt();

        System.out.print("Masukkan nilai 2 : ");
        int nil2 = in.nextInt();

        Aritmatika.hitungPengurangan(nil1, nil2);

        System.out.print("Masukkan nilai 1 : ");
        nil1 = in.nextInt();

        System.out.print("Masukkan nilai 2 : ");
        nil2 = in.nextInt();

        Aritmatika.hitungPerkalian(nil1, nil2);

        System.out.print("Masukkan nilai 1 : ");
        int value1 = in.nextInt();

        System.out.print("Masukkan nilai 2 : ");
        int value2 = in.nextInt();

        Aritmatika a = new Aritmatika();
        a.hitungPenjumlahan(value1, value2);

        System.out.print("Masukkan nilai pembagi 1 : ");
        String n1 = in.next();

        System.out.print("Masukkan nilai pembagi 2 :");
        String n2 = in.next();

        System.out.println("Nial pembagian adalah :" +a.hitungPembagian(n1, n2));

    }
}
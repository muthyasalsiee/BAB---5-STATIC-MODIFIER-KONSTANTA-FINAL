package bab5;

public class Operasi {
    
    public static int penjumlahan(int a, int b) {
        return a+b;
    }
    public static int pengurangan(int a, int b) {
        return a-b;
    }
    public static int perkalian(int a, int b) {
        return a*b;
    }
    public static double pembagian(int a, int b) {
        return a/b;

    }

    public void sederhana(int pembilang, int penyebut) {
        int fpb = 1;

        for (int i = 1; i <= pembilang && i<= penyebut; i++) {
            if (pembilang % i == 0 && penyebut % i == 0) {
                fpb = i;
            }
        }

        System.out.println("Hasil Penyederhanaan :" + (pembilang / fpb)+ "/" + (penyebut/ fpb));
    }
}

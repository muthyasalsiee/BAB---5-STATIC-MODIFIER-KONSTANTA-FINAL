package bab5;

public class Jaket {
    final int hargaA = 100000;
    final int hargaB = 125000;
    final int hargaC = 175000;

    public int beliA (int jumlah) {
        if (jumlah > 100) {
            System.out.println("Anda mendapat diskon 5%");
            return jumlah * 95000;
        }   else {
                return jumlah * hargaA;
            }
        }
    public int beliB (int jumlah) {
        if (jumlah > 100) {
            System.out.println("Anda mendapat diskon 4%");
            return jumlah * 120000;
        } else {
                return jumlah *hargaB;
            }
        }

    public int beliC (int jumlah) {
        if (jumlah > 100) {
            System.out.println("Anda mendapat diskon 8,57%");
            return jumlah * 160000;
        }   else {
                return jumlah *hargaC;
            }
        }


    }    

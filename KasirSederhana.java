package tugasPBO4;

import java.util.Scanner;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah memiliki kartu member? (ya/tidak): ");
        String member = input.nextLine();

        System.out.print("Masukkan total belanja: Rp ");
        double totalBelanja = input.nextDouble();

        double diskon = 0;

        if (member.equalsIgnoreCase("ya")) {
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (totalBelanja > 100000) {
                diskon = 10000;
            }
        }

        double totalBayar = totalBelanja - diskon;

        System.out.println("Total belanja : Rp" + totalBelanja);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Total bayar   : Rp" + totalBayar);

        System.out.print("Masukkan uang yang dibayarkan: Rp ");
        double uangBayar = input.nextDouble();

        double kembalian = uangBayar - totalBayar;
        System.out.println("Kembalian     : Rp" + kembalian);
    }
}

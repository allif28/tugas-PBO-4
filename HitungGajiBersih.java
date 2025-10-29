package tugasPBO4;

import java.util.Scanner;

public class HitungGajiBersih {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIK: ");
        String NIK = input.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan kode golongan (1-4): ");
        int kodeGol = input.nextInt();
        input.nextLine(); 
        System.out.print("Masukkan status pernikahan (Menikah/Belum menikah/Cerai): ");
        String status = input.nextLine();
        System.out.print("Masukkan jumlah anak: ");
        int jmlAnak = input.nextInt();

        double gajiPokok = 0;
        switch (kodeGol) {
            case 1: gajiPokok = 1200000; break;
            case 2: gajiPokok = 1500000; break;
            case 3: gajiPokok = 1750000; break;
            case 4: gajiPokok = 2000000; break;
            default: System.out.println("Kode golongan tidak valid!"); return;
        }

        double tunjanganPasangan = 0;
        if (status.equalsIgnoreCase("Menikah") || status.equalsIgnoreCase("Menikah dan punya anak")) {
            tunjanganPasangan = 0.10 * gajiPokok;
        }

        double tunjanganAnak = 0.05 * gajiPokok * jmlAnak;
        double gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;

        System.out.println("\n=== RINCIAN GAJI ===");
        System.out.println("NIK: " + NIK);
        System.out.println("Nama: " + nama);
        System.out.println("Gaji Pokok: Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan: Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak: Rp" + tunjanganAnak);
        System.out.println("Gaji Bersih: Rp" + gajiBersih);
    }
}

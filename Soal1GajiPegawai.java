package pertemuan3;

import java.util.Scanner;

public class Soal1GajiPegawai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nik = "5520125061";
        String nama = "Yandi Apriliansyah";
        String jabatan = "Manajer";

        System.out.print("Masukkan Alamat: ");
        String alamat = input.nextLine();

        double p1 = 2000000; 
        double p2 = 300000;  
        double p3 = 200000;  
        double p4 = 150000;  

        double totalGaji = p1 + p2 + p3 + p4;
        double pajak = 0.10 * (p1 + p2 + p4);
        double gajiBersih = totalGaji - pajak;

        System.out.println("\n--- Slip Gaji ---");
        System.out.println("NIK             : " + nik);
        System.out.println("Nama Karyawan   : " + nama);
        System.out.println("Alamat          : " + alamat);
        System.out.println("Jabatan         : " + jabatan);
        System.out.println("Total Gaji      : " + totalGaji);
        System.out.println("Pajak (10%)     : " + pajak);
        System.out.println("Gaji Bersih     : " + gajiBersih);
    }
}

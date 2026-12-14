package pertemuan3;

import java.util.Scanner;

public class WaktuCetakNovel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah novel: ");
        int jumlahNovel = input.nextInt();

        System.out.print("Masukkan tebal lembar per novel: ");
        int lembarPerNovel = input.nextInt();

        int totalDetik = jumlahNovel * lembarPerNovel; 

        int hari = totalDetik / 86400;
        int sisa = totalDetik % 86400;

        int jam = sisa / 3600;
        sisa = sisa % 3600;

        int menit = sisa / 60;
        int detik = sisa % 60;

        System.out.println("Waktu yang diperlukan:");
        System.out.println(hari + " hari, " + jam + " jam, " + menit + " menit, " + detik + " detik");
    }
}

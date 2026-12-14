package pertemuan3;

import java.util.Scanner;

public class SelisihWaktu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Waktu Pertama (jam menit detik):");
        int j1 = input.nextInt();
        int m1 = input.nextInt();
        int d1 = input.nextInt();

        System.out.println("Waktu Kedua (jam menit detik):");
        int j2 = input.nextInt();
        int m2 = input.nextInt();
        int d2 = input.nextInt();

        int totalDetik1 = j1 * 3600 + m1 * 60 + d1;
        int totalDetik2 = j2 * 3600 + m2 * 60 + d2;

        int selisih = Math.abs(totalDetik2 - totalDetik1);

        int jam = selisih / 3600;
        int sisa = selisih % 3600;
        int menit = sisa / 60;
        int detik = sisa % 60;

        System.out.println("Selisih waktu: " + jam + " jam, " + menit + " menit, " + detik + " detik");
    }
}
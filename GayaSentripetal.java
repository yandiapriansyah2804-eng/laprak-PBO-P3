package pertemuan3;

import java.util.Scanner;

public class GayaSentripetal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan massa (m): ");
        double m = input.nextDouble();

        System.out.print("Masukkan kecepatan (v): ");
        double v = input.nextDouble();

        System.out.print("Masukkan jari-jari (r): ");
        double r = input.nextDouble();

        double fc = (m * v * v) / r;
        System.out.println("Gaya Sentripetal (Fc) = " + fc);
    }
}
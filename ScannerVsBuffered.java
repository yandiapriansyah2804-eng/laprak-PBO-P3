package pertemuan3;

import java.io.*;
import java.util.Scanner;

public class ScannerVsBuffered {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Input angka pakai Scanner: ");
        int angkaScanner = sc.nextInt();

        System.out.print("Input angka pakai BufferedReader: ");
        int angkaBuffered = Integer.parseInt(br.readLine());

        System.out.println("Hasil Scanner        : " + (angkaScanner * 2));
        System.out.println("Hasil BufferedReader : " + (angkaBuffered * 2));
    }
}
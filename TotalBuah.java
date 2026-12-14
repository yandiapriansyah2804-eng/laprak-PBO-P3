package pertemuan3;

import java.io.*;

public class TotalBuah {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Jumlah mangga dibeli: ");
        int mangga = Integer.parseInt(br.readLine());

        System.out.print("Jumlah tetangga penerima jambu: ");
        int tetangga = Integer.parseInt(br.readLine());

        System.out.print("Jambu per tetangga: ");
        int jambuPerOrang = Integer.parseInt(br.readLine());

        System.out.print("Mangga busuk dikembalikan: ");
        int manggaBusuk = Integer.parseInt(br.readLine());

        int totalJambu = tetangga * jambuPerOrang;
        int totalBuah = (mangga - manggaBusuk) + totalJambu;

        System.out.println("Total buah yang dibeli: " + totalBuah + " pcs");
    }
}
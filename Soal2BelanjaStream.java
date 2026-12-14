package pertemuan3;

import java.io.*;

public class Soal2BelanjaStream {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nama          : ");
        String nama = br.readLine();
        System.out.print("Total Belanja : ");
        double totalBelanja = Double.parseDouble(br.readLine());
        System.out.print("Diskon (%)    : ");
        double diskonPersen = Double.parseDouble(br.readLine());
        System.out.print("Bayar         : ");
        double bayar = Double.parseDouble(br.readLine());

        double potongan = totalBelanja * (diskonPersen / 100);
        double total = totalBelanja - potongan;
        double kembalian = bayar - total;

        DataOutputStream dos = new DataOutputStream(new FileOutputStream("struk.dat"));
        dos.writeUTF(nama);
        dos.writeDouble(totalBelanja);
        dos.writeDouble(diskonPersen);
        dos.writeDouble(total);
        dos.writeDouble(bayar);
        dos.writeDouble(kembalian);
        dos.close();

        DataInputStream dis = new DataInputStream(new FileInputStream("struk.dat"));
        System.out.println("\n--- Struk Belanja ---");
        System.out.println("Nama          : " + dis.readUTF());
        System.out.println("Total Belanja : " + dis.readDouble());
        System.out.println("Diskon (%)    : " + dis.readDouble());
        System.out.println("Total         : " + dis.readDouble());
        System.out.println("Bayar         : " + dis.readDouble());
        System.out.println("Kembalian     : " + dis.readDouble());
        dis.close();
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class TokoSerbaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("TOKO SERBA ADA");
        System.out.println("***********************");

        System.out.print("Masukkan Item Barang : ");
        int n = input.nextInt();

        String[] kode = new String[n];
        String[] nama = new String[n];
        int[] harga = new int[n];
        int[] jumlah = new int[n];
        int[] total = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nData ke " + (i + 1));
            System.out.print("Masukkan Kode : ");
            kode[i] = input.next();

            System.out.print("Masukkan jumlah Beli : ");
            jumlah[i] = input.nextInt();

            // Penentuan nama & harga berdasarkan kode
            if (kode[i].equalsIgnoreCase("a001")) {
                nama[i] = "Buku";
                harga[i] = 3000;
            } else if (kode[i].equalsIgnoreCase("a002")) {
                nama[i] = "Pensil";
                harga[i] = 4000;
            } else if (kode[i].equalsIgnoreCase("a003")) {
                nama[i] = "Pulpen";
                harga[i] = 5000;
            } else {
                nama[i] = "Tidak Diketahui";
                harga[i] = 0;
            }

            total[i] = harga[i] * jumlah[i];
        }

        // OUTPUT
        System.out.println("\nTOKO SERBA ADA");
        System.out.println("==============================================================");
        System.out.println("No  Kode  Nama Barang  Harga  Jumlah  Total");
        System.out.println("==============================================================");

        int totalBayar = 0;

        for (int i = 0; i < n; i++) {
            System.out.printf("%-3d %-5s %-12s %-6d %-7d %-7d\n",
                    (i + 1), kode[i], nama[i], harga[i], jumlah[i], total[i]);

            totalBayar += total[i];
        }

        System.out.println("==============================================================");
        System.out.println("Total Bayar : " + totalBayar);

        input.close();
    }
}

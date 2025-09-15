package Scanner;

import java.util.Scanner;

public class PerulanganWhileBuku {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;
        int harga;

        System.out.println("Masukkan harga setiap buku (masukkan 0 untuk selesai):");
        while (true) {
            System.out.print("Harga buku: ");
            harga = input.nextInt();
            if (harga == 0) {
                break;
            }
            total += harga;
        }
        System.out.println("Total harga semua buku: " + total);
    }
}

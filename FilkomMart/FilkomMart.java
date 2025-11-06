package FilkomMart;

import java.util.Scanner;

public class FilkomMart {
    Barang[] dfBarang;

    public FilkomMart() {
        dfBarang = new Barang[5];
        dfBarang[0] = new Barang("Beras", 55000);
        dfBarang[1] = new Barang("Gula", 10000);
        dfBarang[2] = new Barang("Minyak Goreng", 56000);
        dfBarang[3] = new Barang("Sabun", 15000);
        dfBarang[4] = new Barang("Telur", 2500);
    }

    public Barang cariBarang(String nama) {
        for (int i = 0; i < dfBarang.length; i++) {
            if (dfBarang[i].getNama().equalsIgnoreCase(nama)) {
                return dfBarang[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FilkomMart mart = new FilkomMart();

        System.out.print("Masukkan jumlah barang yang dibeli: ");
        int n = sc.nextInt();
        sc.nextLine();

        int[] harga = new int[n];
        int[] jumlah = new int[n];
        int[] total = new int[n];
        String[] namaBarang = new String[n];
        int subtotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = sc.nextLine();
            Barang b = mart.cariBarang(nama);

            if (b != null) {
                namaBarang[i] = b.getNama();
                harga[i] = b.getHarga();
                System.out.print("Jumlah satuan: ");
                jumlah[i] = sc.nextInt();
                sc.nextLine();
                total[i] = harga[i] * jumlah[i];
                subtotal += total[i];
            } else {
                System.out.println("Barang tidak tersedia di FilkomMart!");
                i--;
            }
        }

        System.out.println("\n==================== STRUK BELANJA ====================");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Nama", "Harga", "Jumlah", "Total");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s %-10d %-10d %-10d\n",
                    namaBarang[i], harga[i], jumlah[i], total[i]);
        }

        System.out.println("--------------------------------------------------------");
        System.out.println("Subtotal: Rp " + subtotal);
        System.out.println("========================================================");
    }
}

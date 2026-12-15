import java.util.Scanner;
public class Kafe02 {
    
        public static void Menu(String namaPelanggan, boolean isMember) { 
            System.out.println("Selamat datang, " + namaPelanggan + "!");

            if (isMember) {
                System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
            }
            System.out.println("===== MENU RESTO KAFE =====");
            System.out.println("1. Kopi Hitam - Rp 15,000");
            System.out.println("2. Cappuccino - Rp 20,000");
            System.out.println("3. Latte - Rp 22,000");
            System.out.println("4. Teh Tarik - Rp 12,000");
            System.out.println("5. Roti bakar - Rp 10,000");
            System.out.println("6. Mie Goreng - Rp 18,000");
            System.out.println("===========================");
            System.out.println("Silahkan pilih menu yang anda inginkan");
            }

        public static int hitungTotalHarga02(int pilihanMenu, int banyakItem) {
            int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
            int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
            return hargaTotal;
        }

        public static int hitungDiskon(int totalHarga,String kodePromo, boolean isMember) {
            int diskon = 0;
            if (kodePromo.equals("DISKON50")) {
            diskon += totalHarga * 50 / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += totalHarga * 30 / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += totalHarga * 10 / 100;
        }
        return diskon;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Apakah Anda member? (true/false): ");
            boolean isMember = sc.nextBoolean();
            sc.nextLine();
            Menu("Andi", isMember);

            int totalKeseluruhan = 0;
            String lanjut;

            do {
                System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
                int pilihanMenu = sc.nextInt();

                if (pilihanMenu < 1 || pilihanMenu > 6) {
                    System.out.println("menu tidak tersedia.");
                } else {
                    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                    int banyakItem = sc.nextInt();
                    totalKeseluruhan += hitungTotalHarga02(pilihanMenu, banyakItem);
                }

                sc.nextLine();
                System.out.print("Apakah Anda ingin memesan lagi? (ya/tidak): ");
                lanjut = sc.nextLine();
            } while (lanjut.equalsIgnoreCase("ya"));

            System.out.println("masukkan kode promo: ");
            String kodePromo = sc.nextLine();

            int diskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
            int totalAkhir = totalKeseluruhan - diskon;

            System.out.println("\nTotal harga pesanan: Rp " + totalKeseluruhan);
            System.out.println("Diskon: Rp " + diskon);
            System.out.println("Total harus dibayar: Rp " + totalAkhir);

            sc.close();
        }
}
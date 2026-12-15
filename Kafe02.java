import java.util.Scanner;
public class Kafe02 {
    
        public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) { 
            System.out.println("Selamat datang, " + namaPelanggan + "!");

            if (isMember) {
                System.out.println("Anda adalah member, dapatkan diskon 10%untuk setiap pembelian!");
            }
            if (jamKunjung >= 14 && jamKunjung <= 16) {
                System.out.println("Happy hour! Diskon 20% untuk semua minuman");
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

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Masukkan nama pelanggan: ");
            String namaPelanggan = sc.nextLine();
            System.out.print("Apakah member? (y/n)?: ");
            Boolean isMember = sc.nextLine().equalsIgnoreCase("y");
            System.out.print("Masukkan jam kunjungan (0-23): ");
            int jamKunjung = sc.nextInt();

            Menu(namaPelanggan, isMember, jamKunjung);

            sc.close();
        }
    }
public class pengunjungKafe02 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung: ");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(4, tamu);

        System.out.println("\nTotal 1 item: Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item: Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item: Rp" + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}

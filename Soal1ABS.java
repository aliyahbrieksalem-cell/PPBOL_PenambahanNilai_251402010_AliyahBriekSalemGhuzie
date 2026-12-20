// Memakai Import Scanner agar program bisa menerima input dari pengguna
import java.util.Scanner;

// Membuat class Soal1
public class Soal1ABS {

    // Membuat method main
    public static void main(String[] args) {
        // Membuat objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // Harga kopi
        int hargaKopi = 5000;
        // Harga teh
        int hargaTeh = 3000;

        // Menampilkan harga kopi
        System.out.print("Jumlah kopi     : ");
        // Menerima input berapa jumlah kopi
        int jumlahKopi = input.nextInt();
        // Menampilkan harga teh
        System.out.print("Jumlah teh      : ");
        // Menerima input berapa jumlah teh 
        int jumlahTeh = input.nextInt();

        // Mengecek apakah jumlah kopi atau teh negatif
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            // Menampilkan pesan jika jumlah kopi atau teh negatif
            System.out.println("Jumlah pesanan anda tidak valid!");
            // Menutup objek Scanner
            input.close();
            // Menghentikan program
            return;
        }
        // Menghitung total harga
        int totalHarga = (hargaKopi * jumlahKopi) + (hargaTeh * jumlahTeh);

        // Menghitung diskon 
        int diskon = 0;
        // Jika total harga lebih dari atau sama dengan 50000, maka mendapat diskon 10%
        if (totalHarga >= 50000) {
            // Menghitung diskon 10% dari total harga
            diskon = totalHarga * 10 / 100;
        }

        // Menghitung total bayar setelah mendapat diskon
        int totalBayar = totalHarga - diskon;

        // Menampilkan total harga
        System.out.println("Total harga     : Rp" + totalHarga);
        // Menampilkan diskon
        System.out.println("Diskon          : Rp" + diskon);
        // Menampilkan total bayar
        System.out.println("Total bayar     : Rp" + totalBayar);

        // Menutup objek Scanner
        input.close();
    }
}
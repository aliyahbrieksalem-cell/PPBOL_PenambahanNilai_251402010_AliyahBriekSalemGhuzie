// Membuat class Soal3
public class Soal3ABS {

    // Membuat method hitungBiaya untuk menghitung biaya parkir berdasarkan jam
    public static int hitungBiaya(int jam) {
        // Variabel biaya menampung hasil hitungan
        int biaya;

        // Jika jam kurang dari atau sama dengan 1
        if (jam <= 1) {
            // maka biaya tetap 3000
            biaya = 3000;
            // Jika jam lebih dari 1
        } else {
            // maka biaya dihitung dengan rumus 3000 + ((jam - 1) * 2000)
            biaya = 3000 + ((jam - 1) * 2000);
        }

        // Jika biaya lebih dari 15000
        if (biaya > 15000) {
            // maka biaya dibatasi maksimal 15000
            biaya = 15000;
        }

        // Mengembalikan nilai biaya
        return biaya;
    }

    // Membuat method main untuk menjalankan program
    public static void main(String[] args) {
        // Menghitung biaya parkir untuk motor dengan durasi 1 jam
        int motor1 = hitungBiaya(1);
        // Menghitung biaya parkir untuk motor dengan durasi 4 jam
        int motor2 = hitungBiaya(4);
        // Menghitung biaya parkir untuk motor dengan durasi 10 jam
        int motor3 = hitungBiaya(10);

        // Menampilkan hasil perhitungan biaya parkir untuk masing-masing motor
        System.out.println("Motor 1 (1 jam) : Rp" + motor1);
        // Menampilkan hasil perhitungan biaya parkir untuk masing-masing motor
        System.out.println("Motor 2 (4 jam) : Rp" + motor2);
        // Menampilkan hasil perhitungan biaya parkir untuk masing-masing motor
        System.out.println("Motor 3 (10 jam): Rp" + motor3);

        // Menghitung total pendapatan dari ketiga motor
        int totalPendapatan = motor1 + motor2 + motor3;
        // Menampilkan total pendapatan dari ketiga motor
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
}
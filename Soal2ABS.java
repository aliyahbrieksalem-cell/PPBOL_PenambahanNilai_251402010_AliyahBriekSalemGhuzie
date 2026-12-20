// Membuat class Soal2
public class Soal2ABS {

    // Membuat method main
    public static void main(String[] args) {
        // Membuat array nilai dengan nilai yang sudah ditentukan
        int[] nilai = {70, 85, 90, 60, 75};

        // Total diawali 0 karena belum ada nilai
        int total = 0;
        // Nilai tertinggi diawali dengan nilai pertama dalam array
        int tertinggi = nilai[0];
        // Nilai terendah diawali dengan nilai pertama dalam array
        int terendah = nilai[0];

        //  Perulangan for supaya semua elemen array diperiksa satu per satu
        for (int i = 0; i < nilai.length; i++) {
            // Menambahkan nilai ke total
            total += nilai[i];

            // Cek apakah nilai saat ini lebih tinggi dari nilai tertinggi
            if (nilai[i] > tertinggi) {
                // Jika iya, maka nilai tertinggi diperbarui
                tertinggi = nilai[i];
            }
            // Cek apakah nilai saat ini lebih rendah dari nilai terendah
            if (nilai[i] < terendah) {
                // Jika iya, maka nilai terendah diperbarui
                terendah = nilai[i];
            }
        }

        // Menghitung rata-rata dengan double supaya hasil bagi tidak dibulatkan
        double rataRata = (double) total / nilai.length;

        // Menampilkan rata-rata
        System.out.println("Rata-rata      : " + rataRata);
        // Menampilkan nilai tertinggi
        System.out.println("Nilai tertinggi: " + tertinggi);
        // Menampilkan nilai terendah
        System.out.println("Nilai terendah : " + terendah);

        // Menentukan status lulus atau remedial berdasarkan rata-rata
        if (rataRata >= 70) {
            // Jika rata-rata lebih dari atau sama dengan 70, maka dinyatakan lulus
            System.out.println("Status         : Lulus");
        // Jika
        } else {
            // rata-rata kurang dari 70, maka dinyatakan remedial
            System.out.println("Status         : Remedial");
        }
    }
}
🧮 Program Rekapitulasi Nilai Siswa
📘 Deskripsi

Program ini dibuat untuk membantu seorang pendidik melakukan rekapitulasi nilai ujian Produktif RPL dari sejumlah siswa.
Program akan meminta input jumlah siswa, kemudian setiap nilai dimasukkan satu per satu. Setelah semua nilai diinput, program akan menghitung dan menampilkan total nilai, rata-rata nilai, serta daftar nilai setiap siswa.

⚙️ Cara Kerja Program

Pengguna memasukkan jumlah siswa.

Jika jumlah siswa ≤ 0, program akan menampilkan pesan kesalahan.

Program meminta nilai untuk setiap siswa.

Jika nilai di luar rentang 0–100, pengguna diminta mengulang input.

Setelah semua nilai valid dimasukkan, program menghitung rata-rata menggunakan rumus:

Rata-rata
=
Total Nilai
Jumlah Siswa
Rata-rata=
Jumlah Siswa
Total Nilai
	​


Program menampilkan hasil rekapitulasi berupa:

Jumlah siswa

Total nilai

Nilai rata-rata

Daftar nilai tiap siswa

🧩 Kode Program
package SOALSULIT_1;
import java.util.Scanner;

public class soalnumber3bagian1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();

        if (jumlahSiswa <= 0) {
            System.out.println("Jumlah siswa harus lebih dari 0!");
            return;
        }

        double[] nilaiSiswa = new double[jumlahSiswa];
        double totalNilai = 0;

        System.out.println("\n=== MASUKKAN NILAI SISWA ===");
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + (i + 1) + ": ");
            double nilai = scanner.nextDouble();

            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai harus antara 0-100! Silakan masukkan kembali.");
                i--; 
                continue;
            }

            nilaiSiswa[i] = nilai;
            totalNilai += nilai;
        }

        double rataRata = totalNilai / jumlahSiswa;

        System.out.println("\n=== HASIL REKAPITULASI NILAI ===");
        System.out.println("Jumlah siswa: " + jumlahSiswa);
        System.out.println("Total nilai: " + totalNilai);
        System.out.println("Nilai rata-rata: " + rataRata);

        System.out.println("\nDaftar Nilai:");
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.println("Siswa ke-" + (i + 1) + ": " + nilaiSiswa[i]);
        }

        scanner.close();
    }
}

🧾 Contoh Hasil Program
Masukkan jumlah siswa: 3

=== MASUKKAN NILAI SISWA ===
Masukkan nilai siswa ke-1: 90
Masukkan nilai siswa ke-2: 80
Masukkan nilai siswa ke-3: 100

=== HASIL REKAPITULASI NILAI ===
Jumlah siswa: 3
Total nilai: 270.0
Nilai rata-rata: 90.0

Daftar Nilai:
Siswa ke-1: 90.0
Siswa ke-2: 80.0
Siswa ke-3: 100.0

🖼️ Screenshot Hasil Program
![soal suit bagian 1](./image.png)
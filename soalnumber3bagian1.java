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
                i--; // Mengulang input untuk siswa yang sama
                continue;
            }
            
            nilaiSiswa[i] = nilai;
            totalNilai += nilai;
        }
        
        // Menghitung nilai rata-rata
        double rataRata = totalNilai / jumlahSiswa;
        
        // Menampilkan hasil
        System.out.println("\n=== HASIL REKAPITULASI NILAI ===");
        System.out.println("Jumlah siswa: " + jumlahSiswa);
        System.out.println("Total nilai: " + totalNilai);
        System.out.println("Nilai rata-rata: " + rataRata);
        
        // Menampilkan semua nilai
        System.out.println("\nDaftar Nilai:");
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.println("Siswa ke-" + (i + 1) + ": " + nilaiSiswa[i]);
        }
        
        scanner.close();
    }
}

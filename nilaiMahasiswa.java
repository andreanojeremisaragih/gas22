import java.util.Scanner;

/*
 * Program : DataNilaiMahasiswa
 * Deskripsi :
 * Program ini digunakan untuk membantu dosen dalam mencatat,
 * menampilkan, serta menganalisis nilai akhir mahasiswa.
 * Program hanya mengolah data 3 mahasiswa dan menyediakan
 * menu interaktif yang berjalan sampai pengguna memilih keluar.
 */
import java.util.Scanner;

public class nilaiMahasiswa {

    public static void main(String[] args) {

        // Scanner untuk menerima input dari keyboard
        Scanner input = new Scanner(System.in);

        // Array untuk menyimpan nama dan nilai 3 mahasiswa
        String[] nama = new String[3];
        int[] nilai = new int[3];

        // Penanda apakah data sudah diisi atau belum
        boolean dataAda = false;

        // Mengatur apakah program dijalankan ulang
        boolean ulang = true;

        // Program akan terus berjalan selama ulang = true
        while (ulang) {

            // Menampilkan menu
            System.out.println("=== MENU DATA NILAI MAHASISWA ===");
            System.out.println("1. Input Nilai Mahasiswa");
            System.out.println("2. Tampilkan Nilai Mahasiswa");
            System.out.println("3. Hitung Lulus dan Tidak Lulus");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");

            int pilihan = input.nextInt();
            input.nextLine(); // membersihkan input

            switch (pilihan) {

                case 1:
                    // Input data mahasiswa
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Masukkan nama mahasiswa ke-" + (i + 1) + ": ");
                        nama[i] = input.nextLine();

                        System.out.print("Masukkan nilai akhir: ");
                        nilai[i] = input.nextInt();
                        input.nextLine();
                    }
                    dataAda = true;
                    System.out.println("Data berhasil disimpan.");
                    break;

                case 2:
                    // Menampilkan data mahasiswa
                    if (!dataAda) {
                        System.out.println("Data belum dimasukkan.");
                    } else {
                        System.out.println("=== DAFTAR NILAI MAHASISWA ===");
                        for (int i = 0; i < 3; i++) {
                            System.out.println(
                                    "Mahasiswa ke-" + (i + 1) +
                                            " | Nama: " + nama[i] +
                                            " | Nilai: " + nilai[i]);
                        }
                    }
                    break;

                case 3:
                    // Menghitung mahasiswa lulus dan tidak lulus
                    if (!dataAda) {
                        System.out.println("Data belum dimasukkan.");
                    } else {
                        int lulus = 0;
                        int tidakLulus = 0;

                        for (int i = 0; i < 3; i++) {
                            if (nilai[i] >= 60) {
                                System.out.println(nama[i] + " : LULUS");
                                lulus++;
                            } else {
                                System.out.println(nama[i] + " : TIDAK LULUS");
                                tidakLulus++;
                            }
                        }

                        System.out.println("Jumlah lulus: " + lulus);
                        System.out.println("Jumlah tidak lulus: " + tidakLulus);
                    }
                    break;

                case 4:
                    // Keluar dari program
                    System.out.println("Program selesai.");
                    ulang = false;
                    continue;

                default:
                    // Jika menu tidak ada
                    System.out.println("Pilihan menu tidak tersedia.");
            }

            // Menanyakan apakah ingin mengulang
            System.out.print("  Ingin mengulang program? (ya/tidak): ");
            String jawab = input.nextLine();

            if (!jawab.equals("ya")) {
                ulang = false;
                System.out.println("Program dihentikan.");
            }
        }

        input.close();
    }
}

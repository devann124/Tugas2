import java.time.LocalDate;
import java.util.Scanner;

class HitungUmurApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean ulang = true;

        while (ulang) {
            System.out.println("=== PROGRAM MENGHITUNG UMUR SESEORANG ===");
            System.out.print("Masukkan nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan tahun lahir: ");
            int tahunLahir = input.nextInt();

            System.out.print("Masukkan bulan lahir (1-12): ");
            int bulanLahir = input.nextInt();

            System.out.print("Masukkan hari lahir (1-31): ");
            int hariLahir = input.nextInt();

            LocalDate lahir = LocalDate.of(tahunLahir, bulanLahir, hariLahir);
            LocalDate sekarang = LocalDate.now();

            int tahun = sekarang.getYear() - lahir.getYear();
            int bulan = sekarang.getMonthValue() - lahir.getMonthValue();
            int hari = sekarang.getDayOfMonth() - lahir.getDayOfMonth();

            if (hari < 0) {
                bulan--;
                hari += 30;
            }
            if (bulan < 0) {
                tahun--;
                bulan += 12;
            }

            System.out.println("\nHalo, " + nama + "!");
            System.out.println("Umur kamu sekarang: " + tahun + " tahun, " + bulan + " bulan, dan " + hari + " hari.");

            /**Fitur prediksi ulang tahun berikutnya
             *
             */
            LocalDate ulangTahunBerikut = lahir.withYear(sekarang.getYear());
            if (ulangTahunBerikut.isBefore(sekarang) || ulangTahunBerikut.isEqual(sekarang)) {
                ulangTahunBerikut = ulangTahunBerikut.plusYears(1);
            }

            int sisaHari = (int) java.time.temporal.ChronoUnit.DAYS.between(sekarang, ulangTahunBerikut);
            System.out.println("Ulang tahun kamu berikutnya dalam " + sisaHari + " hari.");

            System.out.print("\nApakah ingin menghitung lagi? (y/n): ");
            input.nextLine(); // buang newline
            String jawab = input.nextLine();
            if (!jawab.equalsIgnoreCase("y")) {
                ulang = false;
            }
            System.out.println();
        }

        System.out.println("Terima kasih sudah menggunakan program ini!");
        input.close();
    }
}
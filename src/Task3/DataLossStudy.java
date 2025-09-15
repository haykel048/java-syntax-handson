package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // Kasus 3: Konversi Mata Uang
        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 15_750.75; // Rp 15.750,75
        int dollar = (int) (rupiah / 15_000); // Data loss pada pecahan
        System.out.println("Rupiah asli: " + "Rp" + rupiah);
        System.out.println("Dollar hasil konversi (dibulatkan): " + "$" + dollar);

        // Kasus 4: Pengukuran Jarak GPS
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakAsli = 12345.6789; // dalam meter
        float jarakFloat = (float) jarakAsli; // Precision loss
        System.out.println("Jarak asli (double): " + jarakAsli);
        System.out.println("Jarak setelah casting ke float: " + jarakFloat);

        // Kasus 5: Perhitungan Waktu dengan Milidetik
        System.out.println("\n5. Perhitungan Waktu dengan Milidetik:");
        long waktuAsli = 3_600_000L; // 1 jam dalam milidetik
        int waktuInt = (int) waktuAsli; // masih aman
        long waktuSangatBesar = Long.MAX_VALUE; // jumlah ms super besar
        int waktuOverflow = (int) waktuSangatBesar; // Overflow!
        System.out.println("Waktu asli (1 jam, long): " + waktuAsli + " ms -> int: " + waktuInt);
        System.out.println("Waktu super besar (long): " + waktuSangatBesar);
        System.out.println("Setelah casting ke int (overflow): " + waktuOverflow);
    }
}


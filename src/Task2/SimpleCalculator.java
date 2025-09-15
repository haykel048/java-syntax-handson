package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        double tambah = angka1 + angka2;
        double kurang = angka1 - angka2;
        double kali = angka1 * angka2;

        String bagi;
        if (angka2 != 0) {
            bagi = String.valueOf(angka1 / angka2);
        } else {
            bagi = "Tidak bisa dibagi dengan nol!";
        }

        String modulus;
        if (angka2 != 0) {
            modulus = String.valueOf(angka1 % angka2);
        } else {
            modulus = "Tidak bisa modulus dengan nol!";
        }

        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.println(angka1 + " + " + angka2 + " = " + tambah);
        System.out.println(angka1 + " - " + angka2 + " = " + kurang);
        System.out.println(angka1 + " * " + angka2 + " = " + kali);
        System.out.println(angka1 + " / " + angka2 + " = " + bagi);
        System.out.println(angka1 + " % " + angka2 + " = " + modulus);

        scanner.close();

    }
}

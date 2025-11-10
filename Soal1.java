import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka, max, min;

        System.out.println("Masukkan 10 bilangan:");
        angka = input.nextInt();
        max = angka;
        min = angka;

        for (int i = 1; i < 10; i++) {
            angka = input.nextInt();
            if (angka > max) max = angka;
            if (angka < min) min = angka;
        }

        System.out.println("Bilangan terbesar: " + max);
        System.out.println("Bilangan terkecil: " + min);
    }
}
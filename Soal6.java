public class Soal6 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
            if (i == 10) System.out.println(i); // Tidak pernah terpanggil karena i<10
        }
        // Solusi agar angka 11 muncul dua kali:
        for (int i = 0; i <= 11; i++) {
            System.out.println(i);
            if (i == 11) System.out.println(i);
        }
    }
}
import java.util.Scanner; // Mengimpor class Scanner

public class SapaPengguna {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hai, siapa nama kamu? ");

        String nama = scanner.nextLine();

        System.out.println("Senang bertemu denganmu, " + nama + "!");

        System.out.print("Berapa umurmu? ");

        int umur = scanner.nextInt();

        // 7. Tampilkan pesan tentang umur
        System.out.println("Wow, " + umur + " tahun! Selamat belajar Java!");

        // 8. Tutup scanner setelah selesai digunakan
        scanner.close();
    }
}
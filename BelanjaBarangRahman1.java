import java.util.Scanner;

public class BelanjaBarangRahman1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang");
         String nama = input.nextLine();
        System.out.println("Masukkan Harga Barang");
        int harga = input.nextInt();
        input.nextLine();
        System.out.println("Masukkan Nama Barang");
        String nama1 = input.nextLine();
        System.out.println("Masukkan Harga Barang");
        int harga1 = input.nextInt();


        System.out.println("===============================================");
        System.out.println("Barang yang di beli, "+nama+", Dan "+nama1+harga+"dan"+harga1);





    }
}

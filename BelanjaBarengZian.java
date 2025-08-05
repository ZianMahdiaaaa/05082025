
import java.util.Scanner;

public class BelanjaBarengZian {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Masukkan Nama Barang1");
        String NamaBarang1 = input.nextLine();
        System.out.println("Masukkan Harga Barang1");
        double HargaBarang1 = input.nextDouble();
        
        
        System.out.println("Masukkan Nama Barang2");
        String NamaBarang2 = input.next();
        System.out.println("Masukkan Harga Barang2");
        double HargaBarang2 = input.nextDouble();
    
        System.out.println(HargaBarang1 + NamaBarang1 + HargaBarang2 + NamaBarang2);

    }}
import java.util.Scanner;
public class SOAL_C {
    public static void main(String[] args) {
        Scanner baca = new Scanner(System.in);
        System.out.print("Masukkan nama kota : ");
        String namaKota = baca.nextLine();
        double suhuTertinggi = 0;
        for(int i = 1; i <= 3; i++){
            System.out.print("Masukkan suhu ke " + i + " : ");
            double suhuInput = baca.nextDouble();
            if(suhuInput >= suhuTertinggi){
                suhuTertinggi=suhuInput;
            }
        }
        String kategori;
        if(suhuTertinggi>=33){
            kategori = "Panas";
        } else if(suhuTertinggi>=27){
            kategori = "Hangat";
        } else if(suhuTertinggi>=20){
            kategori = "Sejuk";
        } else {
            kategori = "Dingin";
        }
        System.out.println("--- Hasil ---");
        System.out.println(" Kota : " + namaKota);
        System.out.println(" Suhu Tertinggi : " + suhuTertinggi);
        System.out.println(" Kategori : " + kategori);
        }
    }
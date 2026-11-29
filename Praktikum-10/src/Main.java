import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Nominal Belanja : Rp.");
        double jumlah = input.nextDouble();
        System.out.println();
        MetodePembayaran[] daftar = {
                new Tunai("CASH"),
                new KartuKredit("Kartu Kredit"),
                new Ewallet("E-wallet (Dana)"),
                new Ewallet("E-wallet (OVO)")
        };
        MetodePembayaran terbaik = null;
        double totalBersihTerkecil = Double.MAX_VALUE;
        for (MetodePembayaran m : daftar) {
            m.prosesPembayaran(jumlah);
            double Cashback = 0;
            if (m instanceof BisaCashback){
                Cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.println("Cashback : " + Cashback);
            }
            double totalBersih = jumlah + m.hitungBiayaAdmin(jumlah) - Cashback;
            System.out.println("Total Bersih : " + totalBersih);
            if(totalBersih < totalBersihTerkecil){
                totalBersihTerkecil = totalBersih;
                terbaik = m;
            }
        }
        System.out.println("Metode paling hemat : " + terbaik.getNamaMetode());
        System.out.println("Total Bersih : " + totalBersihTerkecil);
        input.close();
    }
}

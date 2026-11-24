public class Struk implements Cetak{
    private String nomorStruk;
    private double totalBayar;
    public Struk(String nomorStruk, double totalBayar){
        this.nomorStruk = nomorStruk;
        this.totalBayar = totalBayar;
    }
    @Override
    public void Cetak(){
        System.out.println("---Struk Pembayaran---");
        System.out.println("Nomor : " + nomorStruk);
        System.out.println("Total Bayar : " + totalBayar);
    }
}

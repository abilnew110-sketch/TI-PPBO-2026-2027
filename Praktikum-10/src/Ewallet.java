public class Ewallet extends MetodePembayaran implements BisaCashback{
    public Ewallet(String namaMetode){
        super(namaMetode);
    }
    @Override
    public double hitungBiayaAdmin(double jumlah){
        return 1000;
    }
    @Override
    public double hitungCashback(double jumlah){
        double Cashback = 0.05 * jumlah;
        if(Cashback > 20000){
            Cashback = 20000;
        }
        return Cashback;
    }
}

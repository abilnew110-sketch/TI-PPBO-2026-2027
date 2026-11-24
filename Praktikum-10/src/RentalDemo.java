public class RentalDemo {
    public static void main(String[] args){
        Kendaraan[] daftar = {
                new Mobil("Avanza"),
                new Motor("Trail KLX"),
                new Mobil("Xenia"),
        };
        int hari = 3;
        double total = 0;
        for (Kendaraan K : daftar){
            double biaya = K.hitungBiayaSewa(hari);
            System.out.println(K.merek  + " : " + biaya);
            total += biaya;
            if(K instanceof BisaOffroad){
                ((BisaOffroad) K).jelajahOffroad();
            }
        }
        System.out.println("Total Sewa " + hari + " hari " + total);
    }
}

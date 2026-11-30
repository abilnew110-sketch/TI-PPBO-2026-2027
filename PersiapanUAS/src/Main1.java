public class Main1 {
    public static void main(String[] args) {
        Kendaraan s = new Kendaraan("Sepeda", 20000);
        System.out.println(s.getNama() + " : " + s.hitungTarif());
        s.setTarifDasar(-1000);
        s.setTarifDasar(25000);
        System.out.println(s.getNama() + " : " + s.hitungTarif());

        Kendaraan[] daftar = new Kendaraan[5];
        daftar[0] = new Kendaraan("Sepeda", 25000);
        daftar[1] = new Mobil("Avanza", 400000, 150000);
        daftar[2] = new Motor("Vario", 100000, 10);
        daftar[3] = new Truk("Hino", 800000, 5);
        daftar[4] = new Mobil("Brio",350000,100000);
        System.out.println("--- Daftar Tarif Sewa ---");
        for (Kendaraan K : daftar) {
            System.out.println(K.getNama() + " : " + K.hitungTarif());
        }
    }
}
class Kendaraan {
    private String nama;
    private double tarifDasar;
    public Kendaraan(String nama, double tarifDasar){
        this.nama = nama;
        this.tarifDasar = tarifDasar;
    }
    public String getNama(){
        return nama;
    }
    public double getTarifDasar(){
        return tarifDasar;
    }
    public void setTarifDasar(double tarifDasar) {
        if (tarifDasar < 0) {
            System.out.println("Tarif tidak boleh negatif");
        } else {
            this.tarifDasar = tarifDasar;
        }
    }
    public double hitungTarif(){
        return tarifDasar;
    }
}
class Mobil extends Kendaraan {
    private double biayaSupir;
    public Mobil(String nama, double tarifDasar, double biayaSupir){
        super(nama,tarifDasar);
        this.biayaSupir = biayaSupir;
    }
    @Override
    public double hitungTarif(){
        return super.hitungTarif() + biayaSupir;
    }
}
class Motor extends Kendaraan {
    private int persenAsuransi;
    public Motor(String nama, double tarifDasar, int persenAsuransi){
        super(nama, tarifDasar);
        this.persenAsuransi = persenAsuransi;
    }
    @Override
    public double hitungTarif(){
        double dasar = super.hitungTarif();
        return dasar + dasar * persenAsuransi / 100;
    }
}
class Truk extends Kendaraan {
    private int tonase;
    public Truk(String nama, double tarifDasar, int tonase){
        super(nama, tarifDasar);
        this.tonase = tonase;
    }
    @Override
    public double hitungTarif(){
        return super.hitungTarif() + tonase * 100000;
    }
}

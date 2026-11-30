public class Main {
    public static void main(String[] args){
        Hewan h1 = new Hewan("Burung",50000);
        System.out.println(h1.getNama() + " : " + h1.hitungBiaya());
        h1.setbiayaDasar(-5000);
        h1.setbiayaDasar(20000);
        System.out.println(h1.getNama() + " : " + h1.hitungBiaya());
        Kucing k = new Kucing("Mimi", 20000,30000);
        Anjing a = new Anjing("Doggo", 50000, 2000);
        System.out.println(k.getNama() + " : " + k.hitungBiaya());
        System.out.println(a.getNama() + " : " + a.hitungBiaya());
    }
}
class Hewan {
    private String nama;
    private double biayaDasar;

    public Hewan(String nama, double biayaDasar){
        this.nama = nama;
        this.biayaDasar = biayaDasar;
    }
    public String getNama(){
        return nama;
    }
    public double getBiayaDasar(){
        return biayaDasar;
    }
    public void setbiayaDasar(double biayaDasar){
        if (biayaDasar >= 0){
            this.biayaDasar = biayaDasar;
        } else {
            System.out.println("Biaya Tidak Boleh Negatif!!");
        }
    }
    public double hitungBiaya(){
        return biayaDasar;
    }
}
class Kucing extends Hewan{
    private double biayaVaksin;
    public Kucing(String nama, double biayaDasar, double biayaVaksin){
        super(nama,biayaDasar);
        this.biayaVaksin = biayaVaksin;
    }
    @Override
    public double hitungBiaya(){
        return super.hitungBiaya() + biayaVaksin;
    }
}
class Anjing extends Hewan{
    private int persenGrooming;
    public Anjing(String nama, double biayaDasar, int persenGrooming){
        super(nama,biayaDasar);
        this.persenGrooming = persenGrooming;
    }
    @Override
    public double hitungBiaya(){
        double dasar = super.hitungBiaya();
        return dasar + dasar * persenGrooming / 100;
    }
}

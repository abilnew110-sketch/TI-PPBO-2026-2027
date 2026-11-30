public class Main {
    public static void main(String[] args){
        Hewan[] daftar = new Hewan[4];
        daftar[0] = new Hewan("Burung", 100000);
        daftar[1] = new Kucing("Mimi", 200000, 30);
        daftar[2] = new Anjing("Doggo", 300000, 20);
        daftar[3] = new Kucing("Tom",120000,25000);
        System.out.println("--- Daftar Biaya Perawatan ---");
        for (Hewan h : daftar) {
            System.out.println(h.getNama() + " : " + h.hitungBiaya());
        }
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

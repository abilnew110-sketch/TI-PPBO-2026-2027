public class Elang extends Hewan implements BisaTerbang{
    public Elang(String nama){
        super(nama);
    }
    @Override
    public void Bersuara(){
        System.out.println(nama + " KRiiik");
    }
    @Override
    public void Terbang(){
        System.out.println(nama + " Terbang Tinggi di angkasa");
    }
}

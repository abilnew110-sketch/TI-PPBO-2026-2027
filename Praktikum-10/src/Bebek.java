public class Bebek extends Hewan implements BisaTerbang, BisaBerenang{
    public Bebek(String nama){
        super(nama);
    }
    @Override
    public void Bersuara(){
        System.out.println(nama + " Kwek Kwek Kwek");
    }
    @Override
    public void Terbang(){
        System.out.println(nama + " terbang rendah");
    }
    @Override
    public void Berenang(){
        System.out.println(nama + " Berenang di Kolam");
    }
}

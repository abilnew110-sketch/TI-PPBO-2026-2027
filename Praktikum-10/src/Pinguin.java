public class Pinguin extends Hewan implements BisaBerenang{
    public Pinguin(String nama){
        super(nama);
    }
    @Override
    public void Berenang(){
        System.out.println(nama + " wush wush ");
    }
    @Override
    public void Bersuara(){
        System.out.println(nama + " enrg enrg enrg ");
    }
}

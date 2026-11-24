public class Kucing extends Hewan{
    public Kucing(String nama){
        super(nama);
    }

    @Override
    public void Bersuara() {
        System.out.println(nama + ": Meong ");
    }
}

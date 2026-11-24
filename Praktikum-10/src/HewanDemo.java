public class HewanDemo {
    public static void main(String[] args){
        Hewan[] daftar = {
                new Kucing("Milo"),
                new Bebek("Donal"),
                new Elang("Garuda"),
                new Pinguin("Orca"),
        };
        for(Hewan H : daftar){
            H.Bersuara();
            if (H instanceof BisaTerbang){
                BisaTerbang BT = (BisaTerbang) H;
                BT.Terbang();
            }
            if (H instanceof BisaBerenang){
                ((BisaBerenang) H).Berenang();
            }
        }
    }
}

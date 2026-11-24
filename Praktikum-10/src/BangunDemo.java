public class BangunDemo {
    public static void main(String[]args){
        BangunDatar[] daftar = {
                new Persegi(5),
                new PersegiPanjang(4,7),
        };
        for (BangunDatar b : daftar){
            b.tampilkanInfo();
            System.out.printf("---");
        }
    }
}

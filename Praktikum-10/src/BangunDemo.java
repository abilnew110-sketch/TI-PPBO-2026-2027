public class BangunDemo {
    public static void main(String[] args) {
        BangunDatar[] daftar = {
                new Persegi(5),
                new PersegiPanjang(7,5),
        };
        for (BangunDatar B : daftar){
            B.tampilkanInfo();
            System.out.printf("---");
        }
    }
}

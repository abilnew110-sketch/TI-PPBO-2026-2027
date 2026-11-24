public class CetakDemo {
    public static void main(String[]args){
        Cetak[] daftar = {
                new Laporan("pembelanjaan bulan ini","Biayanya"),
                new Struk("2025",2000000),
        };
        for (Cetak C : daftar){
            C.Cetak();
        }
    }
}

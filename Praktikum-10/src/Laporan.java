public class Laporan implements Cetak{
    private String judul;
    private String isi;
    public Laporan(String judul, String isi){
        this.judul = judul;
        this.isi = isi;
    }
    @Override
    public void Cetak(){
        System.out.println("---LAPORAN---");
        System.out.println("Judul : : " + judul);
        System.out.println("Isi : " + isi);
    }
}

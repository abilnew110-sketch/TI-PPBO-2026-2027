public class main{
    public static void main(String[] args){
        Karyawan[] daftar = new Karyawan[4];
        daftar[0] = new Karyawan("Andi",2000000);
        daftar[1] = new Manajer("Budi", 3000000,500000);
        daftar[2] = new Programmer("Citra", 2500000,20);
        daftar[3] = new OfficeBoy("Razak",2000000,250000);
        System.out.println("--- Daftar Gaji ---");
        for(Karyawan KW : daftar){
            System.out.println(KW.getNama() + " : " + KW.hitungGaji());
        }
    }
}
class Karyawan {
    private String nama;
    private double gajiPokok;
    public Karyawan(String nama, double gajiPokok){
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }
    public String getNama(){
        return this.nama;
    }
    public double getGajiPokok(){
        return this.gajiPokok;
    }
    public double hitungGaji(){
        return gajiPokok;
    }
}
class Manajer extends Karyawan{
    private double tunjangan;
    public Manajer(String nama, double gajiPokok, double tunjangan){
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }
    @Override
    public double hitungGaji(){
        return super.getGajiPokok() + this.tunjangan;
    }
}
class Programmer extends Karyawan{
    private int persenBonus;
    public Programmer(String nama, double gajiPokok, int persenBonus){
        super(nama, gajiPokok);
        this.persenBonus = persenBonus;
    }
    @Override
    public double hitungGaji(){
        return super.hitungGaji() + super.hitungGaji() * persenBonus / 100;
    }
}
class OfficeBoy extends Karyawan{
    private double pajak;
    public OfficeBoy(String nama, double gajiPokok, double pajak){
        super(nama, gajiPokok);
        this.pajak = pajak;
    }
    @Override
    public double hitungGaji(){
        return super.hitungGaji() - pajak;
    }
}

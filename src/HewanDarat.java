public class HewanDarat {
    
    private String nama;
    private String spesies;
    private String jenisMakanan;
    private String habitat;
    private int umur;
    private int jumlahKaki;
    private double berat;
    private double tinggi;
    protected boolean mamalia;
    public String suaraKhas;

    
    public HewanDarat(String nama, String spesies, String jenisMakanan, String habitat, 
                      int umur, int jumlahKaki, double berat, double tinggi, 
                      boolean mamalia, String suaraKhas) {
        this.nama = nama;
        this.spesies = spesies;
        this.jenisMakanan = jenisMakanan;
        this.habitat = habitat;
        this.umur = umur;
        this.jumlahKaki = jumlahKaki;
        this.berat = berat;
        this.tinggi = tinggi;
        this.mamalia = mamalia;
        this.suaraKhas = suaraKhas;
    }

   
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getBerat() {
        return berat;
    }

    public void setBerat(double berat) {
        this.berat = berat;
    }

    
    public void infoHewan() {
        System.out.println("=== Data Hewan Darat ===");
        System.out.println("Nama           : " + nama);
        System.out.println("Spesies        : " + spesies);
        System.out.println("Jenis Makanan  : " + jenisMakanan);
        System.out.println("Habitat        : " + habitat);
        System.out.println("Umur           : " + umur + " tahun");
        System.out.println("Jumlah Kaki    : " + jumlahKaki);
        System.out.println("Berat          : " + berat + " kg");
        System.out.println("Tinggi         : " + tinggi + " cm");
        System.out.println("Mamalia        : " + (mamalia ? "Ya" : "Tidak"));
        System.out.println("Suara Khas     : " + suaraKhas);
    }

    public void makan() {
        System.out.println(nama + " sedang makan " + jenisMakanan + ".");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur di " + habitat + ".");
    }

    public void berjalan() {
        System.out.println(nama + " berjalan dengan " + jumlahKaki + " kaki.");
    }

    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara khas: " + suaraKhas);
    }

    public void bertambahUmur() {
        umur++;
        System.out.println(nama + " sekarang berumur " + umur + " tahun.");
    }

    public void makanBanyak(double tambahanBerat) {
        berat += tambahanBerat;
        System.out.println(nama + " makan banyak, berat sekarang " + berat + " kg.");
    }

    public void ubahHabitat(String habitatBaru) {
        this.habitat = habitatBaru;
        System.out.println(nama + " pindah ke habitat baru: " + habitat);
    }

    public void tampilkanStatus() {
        System.out.println(nama + " adalah hewan darat yang aktif dan sehat.");
    }

    public void bermain() {
        System.out.println(nama + " sedang bermain di habitatnya.");
    }
}

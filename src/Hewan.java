public class Hewan {
    
    private String nama;
    protected int umur;
    protected double berat;
    private String jenis;
    public String habitat;

  
    public Hewan(String nama, int umur, double berat, String jenis, String habitat) {
        this.nama = nama;
        this.umur = umur;
        this.berat = berat;
        this.jenis = jenis;
        this.habitat = habitat;
    }

    
    public String getNama() {
        return nama;
    }

    
    public void info() {
        System.out.println("Nama Hewan       : " + nama);
        System.out.println("Umur             : " + umur + " tahun");
        System.out.println("Berat            : " + berat + " kg");
        System.out.println("Jenis            : " + jenis);
        System.out.println("Habitat          : " + habitat);
    }

    
    public void makan() {
        System.out.println(nama + " sedang makan makanan umum.");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur.");
    }

    
    public void tidur(int jamTidur) {
        System.out.println(nama + " tidur selama " + jamTidur + " jam.");
    }

    
    public void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }
}

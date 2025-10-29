public class HewanDarat extends Hewan {
    private int jumlahKaki;
    private String jenisKulit;
    private boolean mamalia;

    
    public HewanDarat(String nama, int umur, double berat, String jenis, String habitat,
                      int jumlahKaki, String jenisKulit, boolean mamalia) {
        super(nama, umur, berat, jenis, habitat);
        this.jumlahKaki = jumlahKaki;
        this.jenisKulit = jenisKulit;
        this.mamalia = mamalia;
    }

    
    @Override
    public void makan() {
        System.out.println(getNama() + " sedang makan rumput atau daging di darat.");
    }

    
    public void berjalan() {
        System.out.println(getNama() + " berjalan dengan " + jumlahKaki + " kaki.");
    }

    public void bersuara() {
        System.out.println(getNama() + " mengeluarkan suara khas hewan darat.");
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jumlah Kaki      : " + jumlahKaki);
        System.out.println("Jenis Kulit      : " + jenisKulit);
        System.out.println("Mamalia          : " + (mamalia ? "Ya" : "Tidak") + "\n");
    }
}

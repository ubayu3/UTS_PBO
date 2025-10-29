public class HewanLaut extends Hewan {
    private String jenisAir;
    private double kecepatanRenang;
    private boolean bertulang;

   
    public HewanLaut(String nama, int umur, double berat, String jenis, String habitat,
                     String jenisAir, double kecepatanRenang, boolean bertulang) {
        super(nama, umur, berat, jenis, habitat);
        this.jenisAir = jenisAir;
        this.kecepatanRenang = kecepatanRenang;
        this.bertulang = bertulang;
    }

    
    @Override
    public void tidur() {
        System.out.println(getNama() + " tidur sambil mengapung di " + jenisAir + ".");
    }

    
    public void berenang() {
        System.out.println(getNama() + " berenang dengan kecepatan " + kecepatanRenang + " km/jam.");
    }

    public void menyelam() {
        System.out.println(getNama() + " sedang menyelam di laut.");
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jenis Air        : " + jenisAir);
        System.out.println("Kecepatan Renang : " + kecepatanRenang + " km/jam");
        System.out.println("Bertulang        : " + (bertulang ? "Ya" : "Tidak") + "\n");
    }
}

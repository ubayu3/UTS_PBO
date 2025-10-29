public class App {
    public static void main(String[] args) {
        Hewan h1 = new Hewan("Beruang", 5, 10.5, "Omnivora", "Darat");
        Hewan d1 = new HewanDarat("Singa", 8, 190.2, "Karnivora", "Savanna", 4, "Bulu", true);
        Hewan l1 = new HewanLaut("Lumba-Lumba", 12, 150.0, "Mamalia", "Laut", "Air Asin", 25.5, true);

        System.out.println("=== Data Hewan Umum ===");
        h1.info();
        h1.makan();
        h1.tidur();
        h1.tidur(6);

        System.out.println("\n=== Data Hewan Darat ===");
        d1.info();
        d1.makan(); 
        ((HewanDarat) d1).berjalan();
        ((HewanDarat) d1).bersuara();

        System.out.println("\n=== Data Hewan Laut ===");
        l1.info();
        l1.tidur(); 
        ((HewanLaut) l1).berenang();
        ((HewanLaut) l1).menyelam();
    }
}

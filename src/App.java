public class App {
    public static void main(String[] args) {
        HewanDarat hewan = new HewanDarat(
            "anjing", "Buldog", "Daging", "Hutan", 
            12, 4, 5.0, 30, true, "menggonggong"
        );

        hewan.infoHewan();
        hewan.makan();
        hewan.tidur();
        hewan.berjalan();
        hewan.bersuara();
        hewan.bermain();
    }
}

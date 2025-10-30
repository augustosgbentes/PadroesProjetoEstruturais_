public class Main {
    public static void main(String[] args) {
        Forest forest = new Forest();
        for (int i = 0; i < 3; i++) forest.plantTree(i, i + 1, "Carvalho", "Verde", "Rugosa");
        for (int i = 0; i < 2; i++) forest.plantTree(i + 10, i + 20, "Pinheiro", "Escuro", "Lisa");
        forest.draw();
    }
}

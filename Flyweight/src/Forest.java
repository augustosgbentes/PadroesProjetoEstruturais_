import java.util.ArrayList;
import java.util.List;

public class Forest {
    private final List<Tree> trees = new ArrayList<>();
    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType type = TreeTypeFactory.get(name, color, texture);
        trees.add(new Tree(x, y, type));
    }
    public void draw() {
        for (Tree t : trees) t.draw();
        System.out.println("Tipos únicos reutilizados: " + TreeTypeFactory.typesCreated());
    }
}

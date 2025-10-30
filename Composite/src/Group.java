import java.util.ArrayList;
import java.util.List;

public class Group implements Graphic {
    private final String name;
    private final List<Graphic> children = new ArrayList<>();
    public Group(String name) { this.name = name; }
    public void add(Graphic g) { children.add(g); }
    public void remove(Graphic g) { children.remove(g); }
    public void draw() {
        System.out.println("Grupo " + name);
        for (Graphic g : children) g.draw();
    }
}

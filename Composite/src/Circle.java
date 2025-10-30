public class Circle implements Graphic {
    private final String name;
    public Circle(String name) { this.name = name; }
    public void draw() { System.out.println("Desenhando círculo " + name); }
}

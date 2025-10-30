public class Square implements Graphic {
    private final String name;
    public Square(String name) { this.name = name; }
    public void draw() { System.out.println("Desenhando quadrado " + name); }
}

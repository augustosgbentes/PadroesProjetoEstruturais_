public class Main {
    public static void main(String[] args) {
        Graphic c1 = new Circle("C1");
        Graphic s1 = new Square("S1");

        Group grupoA = new Group("A");
        grupoA.add(c1);
        grupoA.add(s1);

        Group grupoB = new Group("B");
        grupoB.add(new Circle("C2"));
        grupoB.add(grupoA);

        grupoB.draw();
    }
}

public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Rectangle("red", 4, 5);
        Shape s2 = new Triangle("blue", 3, 5);

        System.out.println(s1);
        System.out.println("Area = " + s1.getArea());

        System.out.println(s2);
        System.out.println("Area = " + s2.getArea());
    }
}
public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double getArea();   // dòng cần có

    @Override
    public String toString() {
        return "Shape[color=" + color + "]";
    }
}
public class Circle {

    private static double pi ;
    private double radius ;

    public Circle() {
    }
    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {

        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public static double getPi() {
        return pi;
    }

    public static void setPi(double pi) {
        Circle.pi = pi;
    }

    public double area() {
        return pi*(radius*radius);
    }
    public double circumference() {
        return 2*pi*radius;
    }

}

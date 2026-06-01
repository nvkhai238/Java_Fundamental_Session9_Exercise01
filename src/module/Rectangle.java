package module;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return this.width * this.height;
    }

    public double getPerimeter() {
        return (this.width + this.height) * 2;
    }

    public void printInfo() {
        System.out.printf("Hình chữ nhật [Rộng: %.2f | Cao: %.2f]\n", this.width, this.height);
        System.out.printf("- Diện tích: %.2f\n", this.getArea());
        System.out.printf("- Chu vi: %.2f\n", this.getPerimeter());
    }
}

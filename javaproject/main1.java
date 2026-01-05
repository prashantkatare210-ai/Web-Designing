
abstract class Shape {
    abstract void area();     
    abstract void perimeter();
}


class Rectangle extends Shape {
    int length, breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        System.out.println("Rectangle Area = " + (length * breadth));
    }

    void perimeter() {
        System.out.println("Rectangle Perimeter = " + 2 * (length + breadth));
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("Name = Prashant Katare\n");

        Shape obj = new Rectangle(10, 5);

        obj.area();
        obj.perimeter();
    }
}

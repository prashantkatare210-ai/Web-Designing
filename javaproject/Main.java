class Rectangle {
    int length, breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    int area() {
        return length * breadth;
    }

    int perimeter() {
        return 2 * (length + breadth);
    }
}

class Box extends Rectangle {
    int height;

    Box(int length, int breadth, int height) {
        super(length, breadth);  // calling parent constructor
        this.height = height;    // using this keyword
    }

    int volume() {
        return length * breadth * height;
    }

    int areaOfBox() {
        return 2 * (length * breadth + breadth * height + height * length);
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        Box b = new Box(10, 5, 3);

        System.out.println("Name = Prashant Katare");

        System.out.println("\n--- Rectangle ---");
        System.out.println("Area = " + r.area());
        System.out.println("Perimeter = " + r.perimeter());

        System.out.println("\n--- Box ---");
        System.out.println("Surface Area = " + b.areaOfBox());
        System.out.println("Volume = " + b.volume());
    }
}



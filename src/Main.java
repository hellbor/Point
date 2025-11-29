void main() {
    Point point = new Point(10, 20);
    point.print();

    Rectangle rectangle1 = new Rectangle(5,10);
    Rectangle rectangle2 = new Rectangle();

    System.out.println(rectangle1.area());
    System.out.println(rectangle1.perimeter());

    System.out.println(rectangle2.area());
    System.out.println(rectangle2.perimeter());
    }


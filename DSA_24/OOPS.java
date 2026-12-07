class pen {
    String color;
    String type;

    public void write() {
        System.out.println("Something write");
    }

    public void printcolor() {
        System.out.println(this.color);
    }
}

public class OOPS {
    public static void main(String[] args) {
        pen pen1 = new pen();
        pen1.color = "red";
        pen1.type = "gel";

        pen pen2 = new pen();
        pen2.color = "Black";
        pen2.type = "BallPoint";

        // pen1.write();

        pen1.printcolor();
        pen2.printcolor();

    }
}
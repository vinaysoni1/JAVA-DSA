// Inheritance
class shape {
    public void area() {
        System.out.println("display area");
    }
}

// Single level
class squre extends shape {
    public void area(int l) {
        System.out.println(.5 * l * l);
    }

}

class squre1 extends shape {   //multilevel~
    public void area(int l) {
        System.out.println(.5 * l * l);
    }

}

public class Inheritance {
    public static void main(String[] args) {

        squre s1 = new squre();
        s1.area(2);

        squre1 s2 = new squre1();
        s2.area(2);

    }
}

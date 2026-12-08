// import java.util.*;
// import bank;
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
// heirarchial inheritance
class circle extends shape {
    public void area(int r) {
        System.out.println((3.14) * r * r);
    }

}

public class heirarchial {
    public static void main(String[] args) {

        // squre s1 = new squre();
        // s1.area(2);

        // circle s2 = new  circle();
        // s2.area(5);
        // bank.Acount account1 = new  bank.Acount();
        // account1.name="customer1";


    }
}

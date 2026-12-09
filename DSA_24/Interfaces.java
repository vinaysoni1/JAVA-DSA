interface Animals {
    int eye =2;  //All the fields in interfaces are public, static and final by default.
    public void walk();  //All methods are public & abstract by default. (Public)
}

interface hurvivore{  //multiple interface

}
class Horse implements Animals,hurvivore {
    public void walk() {
        System.out.println("Horse walk on 4 legs");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Horse horse= new Horse();
        horse.walk();

    }
}

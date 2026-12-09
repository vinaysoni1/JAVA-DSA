abstract class Animals{
    abstract void walk();
}
class Horse extends Animals{
    public void  walk(){
        System.out.println("horse walk on 4 legs");
    }
}
class chicken extends Animals{
    public void  walk(){
        System.out.println("chicken walk on 2 legs");
    }
}

public class Abstraction {
    // abstraction
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
        
    }
}

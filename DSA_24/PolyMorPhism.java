class Student {
    String name;
    int age;

    // polymorphism

    public  void prinInfo(String name){
        System.out.println(name);
    }

     public  void prinInfo(int age){
        System.out.println(age);
    }

     public  void prinInfo(String name,int age){
        System.out.println(name + " "+ age);
    }
}

public class PolyMorPhism {
    public static void main(String[] args) {

        Student s1 =new Student();
        s1.name ="Vinay Soni";
        s1.age= 20;

        s1.prinInfo(s1.name  , s1.age);
        
    }
}

class student {
    String name;
    static String school;

    public static void schoolchange() {
        school = "newschool";
    }
}

public class Staticss {
    public static void main(String[] args) {
        student.school = "niwar";
        student st1 = new student();
        st1.name = "vinay";
        System.out.println(st1.name);
        System.out.println(student.school);

    }
}

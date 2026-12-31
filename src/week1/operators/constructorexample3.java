package week1.operators;
class Student {
    String name;
    int id;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public Student(String name){
        System.out.println("roll no:" +id);
        System.out.println("name:" +name);
    }
}
public class constructorexample3 {
    public static void main(String[] args) {
       Student obj = new Student(101, "vyshu");
    }
}
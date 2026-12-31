package week2;
class Student {
    String name;
    int id;

   public Student(int id, String name) {
       this.id = id;
       this.name = name;
    }
    public Student(String name){
        System.out.println(name);
    }
}
public class constructorexample1 {
    public static void main(String[] args) {
        Student obj = new Student("vyshu");
    }
}
package week1.operators;

public class example1 {
    public static void main(String[] args) {
       math obj = new math();
       int result = obj.add(10,20);
        System.out.println(result);
    }
}
class math{
    int add(int a, int b){
        return a + b;
    }
}
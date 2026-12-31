package week4;
//comiletime polymorphism
class Mat {
    int add(int a, int b) {
        return  a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class polymorphismEx {
    public static void main(String[] args) {

        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 26,78));
    }
}
/*
polymorphism - 2 types
compiletime polymorphism (method overloading)
runtime polymorphism (method overriding)
----------------------------------------
compiletime polymorphism (method overloading)
---------------------------------------
same class
method name should be same
return type should be same
no.of parameters should be different
------------------------------------
runtime polymorphism (method overriding)
---------------------------------------
multiple classes
method name should be same
return type should be same
no.of parameters should be same
 */

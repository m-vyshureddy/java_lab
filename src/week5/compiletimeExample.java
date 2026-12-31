package week5;
class child {
    String eat() {
        return "heavy eating";
    }
    String eat(String cookies) {
        return cookies;
    }
}

public class compiletimeExample {
    public static void main(String[] args) {
        child obj = new child();
        String res1 = obj.eat();
        String res2 = obj.eat("noice");
        System.out.println(res1);
        System.out.println(res2);


    }
}

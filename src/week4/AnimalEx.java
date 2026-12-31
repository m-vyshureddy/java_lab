package week4;
class Tiger {
    void eat() {
        System.out.println("heavy eating");
    }

    void eat(String MUTTON) {
        System.out.println("MUTTON");
    }
}

public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj = new Tiger();
        obj.eat();
        obj.eat("vyshu mutton curry");

    }
}

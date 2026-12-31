package week7;
abstract class ranbirkapoor {
    abstract void outfit();
}
class nagachaitanya extends ranbirkapoor {

    @Override
    void outfit() {
        System.out.println("i know outfit");
    }
}
public class movieEX {
    public static void main(String[] args) {
        ranbirkapoor obj = new nagachaitanya();
        obj.outfit();
    }
}

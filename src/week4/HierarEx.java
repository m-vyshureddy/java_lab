package week4;

class Father {
    void tall(){
        System.out.println("tall");
    }
}
class brother extends Father {

}
class sister extends Father {

}
public class HierarEx {
    public static void main(String[] args) {
        sister obj = new sister();
        System.out.println("height tall");

    }

}
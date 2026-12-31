package week6;
class vyshuFather {
    void laddu() {
        System.out.println("vyshuFather won");
    }
}
class vyshu extends vyshuFather {
    void laddu() {
        System.out.println("vyshu won");
    }
    void jumka() {
        System.out.println("lakme jumka");
}

}
public class runtimepolymorphismEx {
    public static void main(String[] args) {
//        vyshuFather obj1 = new vyshuFather();
//       vyshu obj2 = new vyshu();

        vyshuFather obj = new vyshu();
        obj.laddu();


    }
}
/*
vyshufather obj = new nithya();
 refernce            actual object
 */
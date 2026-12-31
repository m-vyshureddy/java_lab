package week5;
class Ammamma {

}
class Amma extends Ammamma {

}
class  son extends Amma {

}
public class Instanceofexample {
    public static void main(String[] args) {
        son obj = new son();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof Ammamma);
        System.out.println(obj instanceof Amma);
        System.out.println();

        Ammamma obj2 = new Amma();
        System.out.println();

        System.out.println(obj2 instanceof son);
        System.out.println(obj2 instanceof Ammamma);
        System.out.println(obj2 instanceof Amma);

        Ammamma obj3 = new son();

        System.out.println(obj3 instanceof son);
        System.out.println(obj3 instanceof Ammamma);
        System.out.println(obj3 instanceof Amma);

    }
}
/*
instance of an operator used too check whether an object belongs
to a particular class, subclass, or implements a particular interface.

instance checks the actual object type,
not just the reference variable type.
 */
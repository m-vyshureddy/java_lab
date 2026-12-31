package week7;
abstract class jannuu{
    abstract void helicoptershot();

}
class vyshu extends jannuu{

    @Override
    void helicoptershot() {
        System.out.println("she doestnt know helicoptor shot");{
            jannuu obj = new vyshu();
            obj.helicoptershot();
        }
    }
}
public class abstractioEx {
    public static void main(String[] args) {

    }

}
/*
Abstraction - 2 types
abstract class
interface
hiding implementation,showing only essential parts
Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */
/*
abstraction - 2types
abstract class
interface
hiding implementation,showing only essential parts
Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it
 */
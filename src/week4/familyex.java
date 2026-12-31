package week4;


    class GrandMother {
        void chubby() {
            System.out.println("chubby");
        }
    }
    class Mother extends GrandMother {

    }

    class vyshu extends Mother{
        void chubby() {
            System.out.println("more chubby");
        }
    }

public class familyex {
    public static void main(String[] args) {

        vyshu obj = new vyshu();
        obj.chubby();
    }
}

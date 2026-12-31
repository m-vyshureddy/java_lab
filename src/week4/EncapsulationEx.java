package week4;

class Student {
    int sid;
    String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {

        Student obj = new Student();
        obj.setSid(-240);
        obj.setName("vyshnavi reddy");

        System.out.println(obj.name);
        System.out.println(obj.sid);
    }


}
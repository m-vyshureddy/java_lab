package week4;
class employee{
    public int getEid() {
        return eid;
    }

    public String getName() {
        return name;
    }

    public employee(int eid, String name) {
        this.eid = eid;
        this.name = name;
    }

    int eid;
    String name;

    public void setName(String name) {
        this.name = name;
    }
}

public class encapsulationex2 {
    public static void main(String[] args) {
        employee obj=new employee( 240,  "vyshu");
        obj.setName("m.vyshu");
        System.out.println(obj.getName());

    }
}

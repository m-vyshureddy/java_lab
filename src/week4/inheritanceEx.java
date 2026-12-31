package week4;

class vyshudad {
    int height() {
        return 6;
    }

}

class vysh extends vyshudad {
    int height(){
        return 56;
    }
}


public class inheritanceEx {
    public static void main(String[] args) {
        vysh obj = new vysh();
        System.out.println(obj.height());
    }
}
/*
inheritance
acquiring properties & methods from 1 class to another class

total 5
single
multi level
hierarchial
java doesnt support multiple & hybrid
 */
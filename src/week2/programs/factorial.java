package week2.programs;

public class factorial {
    public static void main(String[] args) {
        int num = 4;
        if (num == 0) {
            System.out.println();
        }
        int res = 1;
        for (int i = num; i >= 1; i--){
            res = res * i;
        }
        System.out.println(res);
    }
}

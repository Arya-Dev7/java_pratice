package day1;

public class sma {
    public static void main(String[] args) {
        int[] num = {-10, 20, -30, 4, 50};
        int sma = num[0];

        for (int i = 1; i < num.length; i++) {
            if (sma < num[i]) {
                sma = num[i];
            }
        }

        System.out.println("smallest no  is " + sma);
    }
}

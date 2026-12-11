import java.util.*;
public class removedupElement {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4};
        int j = 0;
        for (int i = 0; i < a.length; i++) {
            if (j == 0 || a[i] != a[j - 1]) {
                a[j] = a[i];
                j++;
            }
        }
        System.out.println("k = " + j);
        System.out.println(Arrays.toString(Arrays.copyOf(a, j)));
    }
}

public class palindrome {
    public static void main(String[] args) {

        String s = "sun";
        char[] a = s.toCharArray();

        int left = 0, right = s.length() - 1;

        while (left < right) {
            char temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            left++;
            right--;
        }

        String reversed = new String(a);

        if (s.equals(reversed)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }
    }
}
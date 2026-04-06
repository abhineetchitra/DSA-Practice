public class Questions {
    public static void main(String[] args) {
//        findAllOccurrence(new int[]{3, 2, 4, 5, 6, 2, 7, 2, 2},0,2);
//        numberString(new String[] {"zero","one","two","three","four",
//        "five","six","seven","eight","nine"},1947,0);
//        System.out.println(lengthOfString(0,"hello"));
        System.out.println(countStr("abcab", "abcab".length(), 0,
                "abcab".length() - 1));
    }

    public static void findAllOccurrence(int[] arr, int i, int key) {
        //base case
        if (i == arr.length) {
            return;
        }
        //working
        if (arr[i] == key) {
            System.out.print(i + " ");
        }
        //call
        findAllOccurrence(arr, i + 1, key);
    }

    public static void numberString(String[] arr, int n, int i) {
        if (n == 0) {
            return;
        }
        int lD = n % 10;
        numberString(arr, n / 10, i + 1);
        System.out.print(arr[lD] + " ");
    }

    public static int lengthOfString(int i, String str) {
        if (i == str.length()) return i;
        return lengthOfString(i + 1, str);
    }

    public static int countStr(String s, int n, int i, int j) {
        //base case
        if (n == 1) {
            return 1;
        }
        if (n == 0) {
            return 0;
        }
        int c= countStr(s, n - 1, i + 1, j) + countStr(s, n - 1, i, j - 1)
                - countStr(s, n - 2, i + 1, j - 1);

        if (s.charAt(i) == s.charAt(j)) {
            c++;
        }
        return c;
    }
}

public class FunctionQues {
    public static int avgThree(int a, int b, int c) {
        int avg = (a + b + c) / 3;
        return avg;
    }

    public static boolean checkEven (int n) {
        if (n%2==0) {
            return true;
        }
        return false;
    }

    public static boolean palindrome (int pN) {
        int org = pN;
        int rev=0;
        while (pN>0) {
            int lD = pN % 10;
            rev = (rev *10) + lD;
            pN = pN / 10;
        }
        return org == rev;
    }

    public static int sumDigits (int sN) {
        int sum = 0;
        while (sN>0) {
            int lD = sN % 10;
            sum = sum + lD;
            sN = sN/10;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(avgThree(80,85,70));
        System.out.println(checkEven(3));
        System.out.println(palindrome(121));
        System.out.println(sumDigits(124));
        }
    }
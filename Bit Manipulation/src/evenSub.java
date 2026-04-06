import java.util.*;
public class evenSub {
    public static int evenSuba(int[] nums, int k){
        int c=0, ans=0;
        for(int i=0; i< nums.length; i++){
            if(nums[i]%2==0) c++;
            if(i>k-1 && nums[i-k]%2==0) c--;
            ans=Math.max(ans,c);
        }
        return ans;
    }

    public static int totVowels(String str, int k) {
        char[] ch = str.toCharArray();
        int c = 0, ans = 0;
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
                c++;
            }
            if (i > k - 1 && (ch[i - k] == 'a' || ch[i-k] == 'e' || ch[i-k] == 'i' || ch[i-k] == 'o' || ch[i-k] == 'u')) {
                c--;
            }
            ans = Math.max(ans, c);
        }
        return ans;
    }

    public static void main(String[] args) {
        String s="abcababe";
        int[] nums={2,1,3,4,2,6};
        int k=4;
        System.out.println(totVowels(s,k));
    }
}

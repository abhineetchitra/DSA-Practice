public class RemoveDuplicates {
    public static void main(String[] args) {
        String s="appnnaacolllegeee";
        StringBuilder sb=new StringBuilder();
        int[] arr=new int[26];
        System.out.println(dupes(s,0,sb,arr));
    }
    public static String dupes(String s, int i, StringBuilder sb, int[] arr){
        if(i==s.length()){
            return sb.toString();
        }
        char ch=s.charAt(i);
        if(arr[ch - 'a']==0) {
            sb.append(ch);
            arr[ch-'a']=1;
        }
        return dupes(s,i+1,sb,arr);
    }
}

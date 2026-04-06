public class StaircaseSearch {
    public static boolean searchIn2D(int[][]arr, int key){
        int row=0, col= arr[0].length-1;
        while(row<arr.length && col>=0){
            if(key==arr[row][col]){
                System.out.println("found at " +row+","+col);
                return true;
            }
            else if(key>arr[row][col]){
                row++;
            }
            else {
                col--;
            }
        }
        System.out.println("not found");
        return false;
    }

    public static void main(String[] args) {
        int [][]arr={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        System.out.println(searchIn2D(arr, 37));
        System.out.println(searchIn2D(arr, 33));
        System.out.println(searchIn2D(arr, 29));
    }
}

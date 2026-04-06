public class MatrixDiagonalSum {
    public static int sumMatrix(int[][] arr){
        int sum=0;
//brute force
//        for(int i=0; i<=arr.length-1; i++){
//            for(int j=i; j<=i; j++){
//                sum+=arr[i][j];
//            }
//            for(int j= arr[0].length-1-i; j>= arr[0].length-1-i; j--){
//                if(i==j){
//                    continue;
//                }
//                sum+=arr[i][j];
//            }
//        }

        //optimised

        for(int i=0; i<= arr.length-1; i++){
            sum+=arr[i][i]; //primary diagonal
            int j= arr.length-1-i;
            if(i!=j){
                sum+=arr[i][j]; //secondary diagonal
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[][]arr={
                {1,2,3},
                {4,5,6},
                {7,8,9},
        };
        System.out.println(sumMatrix(arr));
    }
}

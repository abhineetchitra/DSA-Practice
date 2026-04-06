public class SpiralMatrix {
    public static void matrix(int[][] arr){
        int startRow=0, startCol=0,
                endRow=arr.length-1, endCol= arr[0].length-1;
        while (startRow<=endRow && startCol<=endCol){
            //top
            for(int i=startCol; i<=endCol; i++){
                System.out.print(arr[startRow][i]+" ");
            }
            //right
            for(int i=startRow+1; i<=endRow; i++){
                System.out.print(arr[i][endCol]+" ");
            }
            //bottom
            for(int i=endCol-1; i>=startCol; i--){
                //to stop odd element from repeating
                if(startRow==endRow){
                    break;
                }
                System.out.print(arr[endRow][i]+" ");
            }
            //left
            for(int i=endRow-1; i>=startRow+1; i--){
                if(endCol==startCol){
                    break;
                }
                System.out.print(arr[i][startCol]+" ");
            }
            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }
    public static void main(String[] args) {
        int arr[][]= {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21,22,23,24,25}
        };
        matrix(arr);
    }
}
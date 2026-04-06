public class TrappingRainwater {
    public static void main(String[] args) {
        int[] height={4,2,0,6,3,2,5};
        System.out.println(findTotTrappedWat(height));
    }
    public static int findTotTrappedWat(int[] height){
        int totTR=0; int waterLevel;
        // creating leftMax array
        int[] leftMax= new int[height.length];
        leftMax[0]=height[0];
        for(int i=1; i< height.length; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        // creating RightMax array
        int[] rightMax = new int[height.length];
        rightMax[height.length-1]= height[height.length-1];
        for(int i= height.length-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }
        // calculating waterlevel and trapped rainwater in a loop
        for (int i=0; i< height.length; i++){
            waterLevel = Math.min(leftMax[i], rightMax[i]);
            int tR = waterLevel-height[i];
            totTR+=tR;
        }
        return totTR;
    }
}

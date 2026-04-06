public class trappedRain {
    public static int calTotWater(int[] height){
        //left max array
        int[] leftMax = new int[height.length];
        leftMax [0] = height[0];
        for (int i=1; i< height.length; i++){
            leftMax[i]=Math.max(height[i],leftMax[i-1]);
        }
        //right max array
        int[] rightMax = new int[height.length];
        rightMax [height.length-1] = height[height.length-1];
        for(int i=height.length-2; i>=0; i--){
            rightMax[i]= Math.max(height[i],rightMax[i+1]);
        }
        int totalTrappedRainwater=0;
        for(int i=0; i< height.length; i++){
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            int trappedWater = waterLevel-height[i];
            totalTrappedRainwater += trappedWater;
        }
        return totalTrappedRainwater;
    }

    public static void main(String[] args) {
        int [] arr={0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(calTotWater(arr));
    }
}

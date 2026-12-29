class Solution {
    public int trap(int[] height) {
        int rightPoint = height.length - 1;
        int leftPoint = 0;

        int leftMax = 0;
        int rightMax = 0;

        int trappedWater = 0;

        while (leftPoint <= rightPoint) {
            if (leftMax < rightMax) {
                int currHeight = height[leftPoint];
                if (currHeight > leftMax) {
                    leftMax = currHeight;
                }
                else {
                    trappedWater += leftMax - currHeight;
                }
                leftPoint++;
            }
            else {
                int currHeight = height[rightPoint];
                if (currHeight > rightMax) {
                    rightMax = currHeight;
                }
                else {
                    trappedWater += rightMax - currHeight;
                }
                rightPoint--;
            }
        }

        return trappedWater;
    }
}

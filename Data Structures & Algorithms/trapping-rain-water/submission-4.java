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

                leftMax = Math.max(leftMax, currHeight);
                trappedWater += leftMax - currHeight;
                leftPoint++;
            }
            else {
                int currHeight = height[rightPoint];

                rightMax = Math.max(rightMax, currHeight);
                trappedWater += rightMax - currHeight;
                rightPoint--;
            }
        }

        return trappedWater;
    }
}

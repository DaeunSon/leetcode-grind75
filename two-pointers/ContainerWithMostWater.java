class Solution {
    public int maxArea(int[] height) {
        
        int start = 0;
        int end = height.length-1;
        int max = 0;

        while(start < end) {
            int area = (end-start) * Math.min(height[start], height[end]);
            if (area > max) max = area;
            if (height[start] < height[end]) start++;
            else end--;
        }

        return max;
    }
}

class Solution {
    public int maxArea(int[] height) {
        // 1. 어떤 유형인지와 그 단서 : 양끝에서 시작해서 높이가 더 작은 막대기의 위치를 옮긴다.
        // 2. 쓸 틀과 이 문제에서 바뀌는 부분 : 이진탐색의 while(left < right)
        // 3. 예상 시간복잡도 : left, right가 만나기 직전이 MaxArea일 경우. while문을 O(n/2)만큼 반복해서 O(n/2)

        int left = 0;
        int right = height.length-1;
        int max = 0; 

        while(left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            if (area > max) {
                max = area;
            }
            if (height[left] < height[right]) left++;
            else right--;
        }

        return max;
    }
}

package cn.bmilk.hot100;

public class Hot51_FindMin {
    public int findMin(int[] nums) {
        return findMin(nums, 0, nums.length-1);
    }

    public int findMin(int[] nums, int left, int right) {
        if(!(left < right)){
            return nums[left];
        }
        if(right -left == 1){
            return Math.min(nums[right], nums[left]);
        }
        int mid = left + (right-left)/2;
        int leftMin = findMin(nums, left, mid);
        int rightMin = findMin(nums, mid, right);
        return Math.min(leftMin, rightMin);
    }

    public int findMin2(int[] nums) {
        int left = 0;
        int right = nums.length-1;

        while (left < right){
            int mid = left + (right - left) /2;

            if(nums[mid] > nums[right]){
                left = mid+1;
            }else {
                right = mid;
            }
        }
        return nums[left];
    }
}

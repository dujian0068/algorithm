package cn.bmilk.hot100;

import java.util.Arrays;

public class Hot47_SearchRange {
    public static void main(String[] args) {
        Hot47_SearchRange hot47SearchRange = new Hot47_SearchRange();
        int[] nums = new int[]{};
        int target = 6;
        int[] ints = hot47SearchRange.searchRange(nums, target);
        System.out.println(Arrays.toString(ints));
    }

    public int[] searchRange(int[] nums, int target) {
        if(nums == null || 0 == nums.length){
            return new int[]{-1, -1};
        }
        int left = 0;
        int right = nums.length -1;
        int[] search = search(nums, target, left, right);
        return search == null ? new int[]{-1, -1} : search;
    }

    public int[] search(int[] nums, int target, int left, int right){
        if(left > right || nums[left] > target || nums[right] < target){
            return null;
        }
        if(nums[left] == target && nums[right] == target){
            return new int[]{left, right};
        }

        int mid = (right -left) /2 + left;
        int[] midSearch = nums[mid] == target ? new int[]{mid, mid} : null;
        int[] leftSearch = null;
        int[] rightSearch = null;
        if(nums[mid] >= target){
            leftSearch= search(nums, target, left, mid - 1);
            leftSearch = merge(leftSearch, midSearch);
        }
        if(nums[mid] <= target){
            rightSearch = search(nums, target, mid + 1, right);
            rightSearch = merge(midSearch, rightSearch);
        }
        return merge(leftSearch, rightSearch);
    }

    private int[] merge(int[] left, int[] right){
        if(left == null){
            return right;
        }
        if(right == null){
            return left;
        }
        left[1] = right[1];
        return left;
    }




    public int[] searchRange2(int[] nums, int target) {
        if(nums == null || 0 == nums.length){
            return new int[]{-1, -1};
        }
        int left = found(nums, target, true);
        int right = found(nums, target, false);
        return new int[]{left, right};
    }

    public int found(int[] nums, int target, boolean first){
        int left = 0;
        int right = nums.length-1;
        int res = -1;

        while (left<=right){
            int mid = (right-left)/2 + left;
            if(nums[mid] == target){
                res = mid;
                if(first){
                    right = mid-1;
                }else {
                    left = mid+1;
                }

            }else if (nums[mid] >target){
                right = mid -1;
            }else {
                left = mid+1;
            }

        }
        return res;
    }


}

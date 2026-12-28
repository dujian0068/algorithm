package cn.bmilk.leetcode;

import java.util.Random;

public class LC912_SortArray {
    public int[] sortArray(int[] nums) {
        sort(nums, 0, nums.length-1);
        return nums;
    }

    public void  sort(int[] nums, int start, int end){
        if(start >= end){
            return;
        }
        Random random = new Random();
        int randIdx = start + random.nextInt(end - start + 1);
        swap(nums, start, randIdx);
        int left = start;
        int right = end;

        int  tmp = start;
        while (left < right){

            while (left < right && nums[right] >= nums[tmp]){
                right--;
            }
            swap(nums, right, tmp);
            tmp = right;

            while (left < right && nums[left] <= nums[tmp]){
                left++;
            }
            swap(nums, left, tmp);
            tmp = left;
        }
        sort(nums, start, tmp-1);
        sort(nums, tmp+1, end);
    }

    private void   swap(int[] nums, int i, int j){
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }



    public int[] sortArray2(int[] nums) {
         sort2(nums, 0 , nums.length-1);
         return nums;
    }

    private void sort2(int[] nums, int left , int right){

        if(left >= right){
            return;
        }
        int base = left;
        int l = left;
        int r = right;

        while (left < right){

            while (left < right && nums[right] >= nums[base]){
                right--;
            }
            while (left < right && nums[left] <= nums[base]){
                left++;
            }
            swap(nums, left, right);
        }
        swap(nums, base, right);
        sort2(nums, l, right-1);
        sort2(nums, right+1, r);
    }
}

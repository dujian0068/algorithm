package cn.bmilk.hot100;

import java.util.PriorityQueue;

public class Hot56_findKthLargest {
    public int findKthLargest(int[] nums, int k) {
        int index = k - 1;

        int l = 0;
        int r = nums.length-1;
        while (l <= r){
            int base = l;
            int left = l;
            int right = r;

            while (left < right) {

                while (left < right && nums[right] <= nums[base]) {
                    right--;
                }
                while (left < right && nums[left] >= nums[base]) {
                    left++;
                }
                swap(nums, left, right);
            }
            swap(nums, base, right);
            if(right == index){
                return nums[index];
            }else if(right > index){
                r = right-1;
            }else {
                l = left+1;
            }
        }
        return 0;
    }

    private void swap(int[] nums, int i, int j){
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }



    public int findKthLargest2(int[] nums, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(k);
        for (int num : nums){
            if(priorityQueue.size() < k){
                priorityQueue.add(num);
            }else if(priorityQueue.peek() < num){
                priorityQueue.poll();
                priorityQueue.add(num);
            }
        }
        return priorityQueue.peek();
    }

}

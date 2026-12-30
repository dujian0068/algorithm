package cn.bmilk.hot100;

public class Hot60_Jump {

    public int jump(int[] nums) {
        int max = 0;
         int[] step = new int[nums.length];

         for (int i = 0; i<= max && i< nums.length; i++){
             if(nums[i] + i > max){

                 int newMax = nums[i] + i;
                 for (int j = max+1; j<= newMax && j<nums.length; j++){
                     step[j] = step[i] + 1;
                 }
                 max = newMax;
                 if(newMax >= nums.length-1){
                     return step[nums.length-1];
                 }

             }
         }
        return 0;
    }
}

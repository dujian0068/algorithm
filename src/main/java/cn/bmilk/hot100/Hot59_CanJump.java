package cn.bmilk.hot100;

public class Hot59_CanJump {

    public boolean canJump(int[] nums) {
        boolean[] dead = new boolean[nums.length];
        return jump(nums, 0, dead);

    }

    public boolean jump(int[] nums, int node, boolean[] dead){
        if(nums[node] >= nums.length -1 -node){
            return true;
        }
        if(dead[node]){
            return false;
        }
        for (int i = 1; i<= nums[node]; i++){
            if(jump(nums, node + i, dead)){
                return true;
            }
        }
        dead[node] = true;
        return false;
    }


    public boolean canJump2(int[] nums) {
        int max = 0;

        for (int i = 0; i<= max && i < nums.length; i++){
            max = Math.max(nums[i]+ i, max);
            if(max >= nums.length - 1){
                return true;
            }
        }
        return false;

    }
}

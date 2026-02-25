//287
class Solution {
    public int findDuplicate(int[] nums) {
        int[] ans = new int[nums.length];

        for(int i = 0; i < nums.length; i++){
            ans[nums[i]]++;
        }
        for(int i = 0; i < nums.length;i++){
            if(ans[i] > 1){
                return i;
            }
        }
        return -1;
    }
}

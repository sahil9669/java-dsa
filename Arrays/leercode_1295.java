
// 1295. Find Numbers with Even Number of Digits

class Solution {
    public int findNumbers(int[] nums) {
        int count =0;
        for(int i=0;i<nums.length;i++){
            int inc=0;
            int check=nums[i];
            while(check!=0){
                inc++;
                check/=10;
            }

            if(inc%2==0){
                count++;
            }
        }

        return count;
    }
}
class Solution {
    public int majorityElement(int[] nums) {
       int count=0, elem=0;
       for(int num : nums){
        if(count==0){
            elem = num;
            count++;
        }else if(num == elem){
            count++;
        }else{
            count--;
        }
       }
       int count1=0;
       for(int num : nums){
        if(num == elem){
            count1++;
        }
       }
       if(count1 > ((nums.length)/2)){
        return elem;
       }
       return -1;
    }
}
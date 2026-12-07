public class largestelment {

    public int largestElement(int[] nums) {
    int large = nums[0];
    for(int i=0 ; i<=nums.length-1 ; i++){
        if (nums[i]>large){
            large=nums[i];
        }

    }return large;

    }
}
    


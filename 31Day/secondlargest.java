public class secondlargest {
    public int secondLargestElement(int[] nums) {
    int n = nums.length;
    if (n<2){
        return -1;
    }
    int large = nums[0];
    for (int i=0 ; i<=n-1; i++){
        if(nums[i]>large){
            large=nums[i];
        }
    }
        int secondLargest = 0;
        boolean hasSecond = false;
 
for (int num : nums) {
            if (num < large) {
                if (!hasSecond || num > secondLargest) {
                    secondLargest = num;
                    hasSecond = true;
                }
            }
        }
 
        if (!hasSecond) {
            return -1;
        }
 
        return secondLargest;
    }
}
 
    


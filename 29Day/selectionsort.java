public class selectionsort {
    public int[] selectionSort(int[] nums) {
         
        for (int i=0 ; i<=nums.length-2 ; i++){
            int minimum = i;
            for (int j=i ; j<=nums.length-1; j++){
                if(nums[j]<nums[minimum]){
                    minimum = j;
                }

            }
            int temp = nums[minimum];
            nums[minimum]=nums[i];
            nums[i]= temp;

    
    }return nums;

}}
    


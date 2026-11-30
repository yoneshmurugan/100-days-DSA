
 
class Solution {
 
    public int mostFrequentElement(int[] arr) {
 
        if (arr.length == 0) {
            return -1;
        }
 
        int answer = arr[0];
        int maxFrequency = 0;
         for (int i = 0; i < arr.length; i++) {
            int currentFrequency = 0;
             for (int j = 0; j < arr.length; j++) {

                if (arr[j] == arr[i]) {
                    currentFrequency++;
                }
            }

                if (currentFrequency > maxFrequency ||
                (currentFrequency == maxFrequency && arr[i] < answer)) {
                maxFrequency = currentFrequency;
                answer = arr[i];
            }
        }
 
        return answer;
    }
}
     




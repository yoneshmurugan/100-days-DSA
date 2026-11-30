
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int mostFrequentElement(int[] arr) {
        if (arr.length == 0) {
            return -1;
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int maxFrequency = 0;
        int answer = arr[0];

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int num = entry.getKey();
            int freq = entry.getValue();

            if (freq > maxFrequency || (freq == maxFrequency && num < answer)) {
                maxFrequency = freq;
                answer = num;
            }
        }

        return answer;
    }
}
     




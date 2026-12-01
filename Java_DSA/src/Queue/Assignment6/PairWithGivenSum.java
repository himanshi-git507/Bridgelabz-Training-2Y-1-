package Queue.Assignment6;

import java.util.HashMap;

class PairWithGivenSum {
    public boolean hasPair(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            int complement = target - num;

            if (map.containsKey(complement)) {
                return true;
            }

            map.put(num, 1);
        }

        return false;
    }
}

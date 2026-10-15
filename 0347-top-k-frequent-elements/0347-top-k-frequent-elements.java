// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         HashMap<Integer, Integer> map = new HashMap<>();

//         ArrayList<Integer> ans = new ArrayList<>();

//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         for (int num : map.keySet()) {
//             if (map.get(num) >= k) {
//                 ans.add(num);
//             }
//         }

//         int[] result = new int[ans.size()];

//         for (int i = 0; i < ans.size(); i++) {
//             result[i] = ans.get(i);
//         }

//         return result;
//     }
// }

import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> Integer.compare(map.get(b), map.get(a)));

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}

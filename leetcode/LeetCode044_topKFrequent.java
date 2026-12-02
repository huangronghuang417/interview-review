import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class LeetCode044_topKFrequent {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. 统计频率
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1])
        );

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            minHeap.offer(new int[]{e.getKey(), e.getValue()});
            if (minHeap.size() > k) {
                minHeap.poll();   // 弹掉当前频率最低的
            }
        }

        int[] res = new                                                          -
    }
}
----------------------------------------------------------------
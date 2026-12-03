import java.util.HashMap;

public class TwoSumDemo {

    // slow way: check every pair, O(n * n)
    static int[] slow(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    // fast way: remember what we have seen, O(n)
    static int[] fast(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int[] a = slow(nums, 9);
        int[] b = fast(nums, 9);
        System.out.println("Slow: " + a[0] + ", " + a[1]);
        System.out.println("Fast: " + b[0] + ", " + b[1]);
    }
}
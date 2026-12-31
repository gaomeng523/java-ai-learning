import java.util.*;

/**
 * LeetCode 1. 两数之和
 * https://leetcode.cn/problems/two-sum/
 *
 * 学员原始提交解法（2026-12-29，两次遍历哈希表）
 */
public class MySolution {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hash = new HashMap<>();

        for(int i = 0 ; i < nums.length ;i++){
            hash.put(nums[i] , i);
        }

        for(int i = 0 ;i < nums.length ; i++){
            int m = target - nums[i];
            if(hash.containsKey(m) && i != hash.get(m))
                return new int[]{i , hash.get(m)};
        }
        return new int[]{0};
    }
}

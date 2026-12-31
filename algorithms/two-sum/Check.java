import java.util.Arrays;

// 复现初稿行为的辅助检查，保留原始解法。
public class Check {
    static void verify(int[] numbers, int target) {
        int[] pair = new MySolution().twoSum(numbers, target);
        if (pair.length != 2 || pair[0] == pair[1]
                || numbers[pair[0]] + numbers[pair[1]] != target) {
            throw new AssertionError(Arrays.toString(numbers));
        }
        System.out.println(Arrays.toString(numbers) + " -> " + Arrays.toString(pair));
    }

    public static void main(String[] args) {
        verify(new int[]{2, 7, 11, 15}, 9);
        verify(new int[]{3, 3}, 6);
        verify(new int[]{3, 2, 4}, 6);
        verify(new int[]{-4, 1, 5}, 1);
        int[] extra = new MySolution().twoSum(new int[]{1, 2}, 9);
        System.out.println("Outside problem constraints: " + Arrays.toString(extra)
                + ", length = " + extra.length);
    }
}

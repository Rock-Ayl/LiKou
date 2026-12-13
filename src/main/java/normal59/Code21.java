package normal59;

import java.util.HashMap;
import java.util.Map;

/**
 * 4140. 统计数位和相等且满足下标间距的数对
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 给你一个长度为 n 的整数数组 nums 和一个整数 d。
 * <p>
 * 如果下标对 (i, j) 满足以下条件，则称它是 有效 下标对：
 * <p>
 * 0 <= i < j < n
 * j - i >= d
 * nums[i] 和 nums[j] 的数位和相等。
 * 返回有效下标对的 数量。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [12,21,30,3], d = 1
 * <p>
 * 输出： 6
 * <p>
 * 解释：
 * <p>
 * nums 中各元素的数位和依次为 [3, 3, 3, 3]。
 * <p>
 * 如果下标对 (i, j) 对应的两个元素的数位和相等，且 j - i >= 1，则该下标对是有效下标对。
 * <p>
 * 有效下标对如下：
 * <p>
 * 当 i = 0 时，有 (0, 1)、(0, 2)、(0, 3)
 * 当 i = 1 时，有 (1, 2)、(1, 3)
 * 当 i = 2 时，有 (2, 3)
 * 因此，答案为 6。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [13,23,5,31], d = 2
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * nums 中各元素的数位和依次为 [4, 5, 5, 4]。
 * <p>
 * 如果下标对 (i, j) 对应的两个元素的数位和相等，且 j - i >= 2，则该下标对是有效下标对。
 * <p>
 * 唯一有效下标对是 (0, 3)。因此，答案为 1。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [5], d = 1
 * <p>
 * 输出： 0
 * <p>
 * 解释：
 * <p>
 * 由于数组中只有一个元素，不存在满足 0 <= i < j < n 的下标对 (i, j)。
 * <p>
 * 因此，答案为 0。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= n == nums.length <= 105
 * 1 <= nums[i] <= 109
 * 1 <= d <= n
 */
public class Code21 {

    public long countPairs(int[] nums, int d) {
        //计数器统计
        Map<Integer, Integer> countMap = new HashMap<>();
        //循环
        for (int i = 0; i < nums.length; i++) {
            //计算数位
            nums[i] = sum(nums[i]);
            //记录缓存+1
            countMap.put(nums[i], countMap.getOrDefault(nums[i], 0) + 1);
        }
        //结果
        long result = 0L;
        //双指针
        int left = 0;
        int right = 0;
        //循环
        while (left < nums.length) {
            //当前数位
            int key = nums[left];
            //如果还不够
            while (right < nums.length && right - left < d) {
                //获取可以
                int otherKey = nums[right];
                //记录缓存-1
                countMap.put(otherKey, countMap.get(otherKey) - 1);
                //下一个
                right++;
            }
            //获取本次结果
            result += countMap.get(key);
            //下一个
            left++;
        }
        //返回
        return result;
    }

    //数位和
    private int sum(int num) {
        //和
        int sum = 0;
        //循环
        while (num != 0) {
            //取余
            sum += num % 10;
            //下一个
            num /= 10;
        }
        //返回
        return sum;
    }

    public static void main(String[] args) {
        new Code21().countPairs(new int[]{12, 21, 30, 3}, 1);
    }

}

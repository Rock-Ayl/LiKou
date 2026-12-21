package normal60;

import java.util.HashMap;
import java.util.Map;

/**
 * 4145. 统计恰好两端等值子数组数目
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 如果一个 子数组 的第一个元素和最后一个元素 相等，且该值在子数组中 恰好出现两次，则称该子数组为 有效的。
 * <p>
 * 返回 nums 中 有效子数组 的数量。
 * <p>
 * 子数组 是数组中连续且 非空 的元素序列。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [1,2,1,2,1]
 * <p>
 * 输出： 3
 * <p>
 * 解释：
 * <p>
 * 子数组 nums[0..2] = [1, 2, 1]，nums[1..3] = [2, 1, 2]，以及 nums[2..4] = [1, 2, 1] 是有效子数组。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [2,2,2]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 子数组 nums[0..1] = [2, 2] 以及 nums[1..2] = [2, 2] 是有效子数组。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [1,2,3]
 * <p>
 * 输出： 0
 * <p>
 * 解释：
 * <p>
 * 不存在有效子数组。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 105
 * 1 <= nums[i] <= 109
 */
public class Code2 {

    public int countSubarrays(int[] nums) {
        //计数器缓存
        Map<Integer, Integer> map = new HashMap<>();
        //循环
        for (int num : nums) {
            //+1
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        //结果
        int sum = 0;
        //循环
        for (Integer count : map.values()) {
            //叠加本次
            sum += count - 1 ;
        }
        //返回结果
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(new Code2().countSubarrays(new int[]{1, 2, 1, 2, 1}));
    }

}

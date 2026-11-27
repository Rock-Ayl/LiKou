package easy44;

/**
 * 4010. 数对的最大强度
 * 算术评级: 3
 * 第 513 场周赛
 * Q1
 * 同步题目状态
 * <p>
 * 1216
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 选择 恰好一对 不同下标 i 和 j。该数对的 强度 定义为：
 * <p>
 * (nums[i] * nums[j]) / gcd(nums[i], nums[j])2
 * <p>
 * 返回所有可能数对中的 最大 强度。
 * <p>
 * gcd(a, b) 表示 a 和 b 的 最大公约数 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [2,3,5]
 * <p>
 * 输出： 15
 * <p>
 * 解释：
 * <p>
 * 选择 i = 1 和 j = 2，得到强度：
 * <p>
 * (3 * 5) / gcd(3, 5)2 = 15 / 1 = 15，这是所有数对中的最大值。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [4,6,8]
 * <p>
 * 输出： 12
 * <p>
 * 解释：
 * <p>
 * 选择 i = 1 和 j = 2，得到强度：
 * <p>
 * (6 * 8) / gcd(6, 8)2 = 48 / 4 = 12，这是所有数对中的最大值。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [3,3]
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * 选择 i = 0 和 j = 1，得到强度：
 * <p>
 * (3 * 3) / gcd(3, 3)2 = 9 / 9 = 1，这是唯一数对的强度。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 2 <= nums.length <= 2000
 * 1 <= nums[i] <= 105
 *
 */
public class Code24 {

    public long maxPairStrength(int[] nums) {
        //结果
        long max = 0L;
        //循环
        for (int i = 0; i < nums.length; i++) {
            //循环2
            for (int j = i + 1; j < nums.length; j++) {
                //计算gcd
                long gcd = gcd(nums[i], nums[j]);
                //计算
                long cur = ((long) nums[i] * nums[j]) / (gcd * gcd);
                //更新
                max = Math.max(max, cur);
            }
        }
        //返回
        return max;
    }

    //最大公约数
    public static long gcd(long a, long b) {
        a = (a == Long.MIN_VALUE) ? Long.MAX_VALUE : Math.abs(a);
        b = (b == Long.MIN_VALUE) ? Long.MAX_VALUE : Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

}

package easy45;

/**
 * 4144. 子数组极值比之和 I
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 对于一个 子数组，设：
 * <p>
 * mx 为子数组的 最大值。
 * mn 为子数组的 最小值。
 * 子数组的 极值比 定义为 mx / mn，其中除法是 精确 执行的，不进行四舍五入。例如，3 / 2 = 1.5 且 7 / 4 = 1.75。
 * <p>
 * 返回 nums 所有子数组的 极值比 之和。
 * <p>
 * 与真实答案误差在 10-5 以内的答案将被接受。标准的 64 位浮点数类型（如 C++ 和 Java 中的 double，JavaScript 中的 Number，以及 Python 中的 float）具有足够的精度来满足此误差范围。
 * <p>
 * 子数组 是数组中连续且非空的元素序列。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [1,3,2]
 * <p>
 * 输出： 10.50000
 * <p>
 * 解释：
 * <p>
 * 子数组	元素	最大值	最小值	极值比
 * nums[0..0]	[1]	1	1	1 / 1 = 1
 * nums[0..1]	[1, 3]	3	1	3 / 1 = 3
 * nums[0..2]	[1, 3, 2]	3	1	3 / 1 = 3
 * nums[1..1]	[3]	3	3	3 / 3 = 1
 * nums[1..2]	[3, 2]	3	2	3 / 2 = 1.5
 * nums[2..2]	[2]	2	2	2 / 2 = 1
 * 所有 6 个子数组的极值比之和为 1 + 3 + 3 + 1 + 1.5 + 1 = 10.5。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [3,7]
 * <p>
 * 输出： 4.33333
 * <p>
 * 解释：
 * <p>
 * 子数组	元素	最大值	最小值	极值比
 * nums[0..0]	[3]	3	3	3 / 3 = 1
 * nums[0..1]	[3, 7]	7	3	7 / 3 ≈ 2.33333
 * nums[1..1]	[7]	7	7	7 / 7 = 1
 * 所有 3 个子数组的极值比之和为 1 + 7 / 3 + 1 ≈ 4.33333。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [6,6,6,6,6]
 * <p>
 * 输出： 15.00000
 * <p>
 * 解释：
 * <p>
 * 所有 15 个子数组的最大值均为 6，最小值也均为 6。因此，每个子数组的极值比为 6 / 6 = 1。
 * <p>
 * 因此，所有子数组的极值比之和为 15。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 100
 * 1 <= nums[i] <= 100
 *
 */
public class Code7 {

    public double extremumRatioSum(int[] nums) {
        //结果
        double sum = 0D;
        //循环
        for (int i = 0; i < nums.length; i++) {
            //最大最小
            int min = nums[i];
            int max = nums[i];
            //循环2
            for (int j = i; j < nums.length; j++) {
                //最大最小
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                //本次结果
                double ratio = (double) max / (double) min;
                //叠加
                sum += ratio;
            }
        }
        //返回
        return sum;
    }

    public static void main(String[] args) {
        Code7 code7 = new Code7();
        double res = code7.extremumRatioSum(new int[]{1, 3, 2});
        System.out.println(res);
    }

}

package normal60;

/**
 * 4149. 子数组极值比之和 III
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 对于一个 子数组，记：
 * <p>
 * mn 为该子数组的 最小值。
 * mx 为该子数组的 最大值。
 * 子数组的 极值比 定义为 mn / mx，其中除法结果 向下取整。例如，2 / 5 = 0，4 / 4 = 1。
 * <p>
 * 返回 nums 的所有子数组的 极值比 之和。
 * <p>
 * 子数组 是数组中一段连续且非空的元素序列。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [2,2,5]
 * <p>
 * 输出： 4
 * <p>
 * 解释：
 * <p>
 * 子数组	元素	最小值	最大值	极值比
 * nums[0..0]	[2]	2	2	2 / 2 = 1
 * nums[0..1]	[2, 2]	2	2	2 / 2 = 1
 * nums[0..2]	[2, 2, 5]	2	5	2 / 5 = 0
 * nums[1..1]	[2]	2	2	2 / 2 = 1
 * nums[1..2]	[2, 5]	2	5	2 / 5 = 0
 * nums[2..2]	[5]	5	5	5 / 5 = 1
 * 这 6 个子数组的极值比之和为 1 + 1 + 0 + 1 + 0 + 1 = 4。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [4,8]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 子数组	元素	最小值	最大值	极值比
 * nums[0..0]	[4]	4	4	4 / 4 = 1
 * nums[0..1]	[4, 8]	4	8	4 / 8 = 0
 * nums[1..1]	[8]	8	8	8 / 8 = 1
 * 这 3 个子数组的极值比之和为 1 + 0 + 1 = 2。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [1]
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * 唯一的子数组是 [1]，其极值比为 1 / 1 = 1。因此，答案为 1。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 105
 * 1 <= nums[i] <= 109
 */
public class Code3 {

    public long extremumRatioSum(int[] nums) {
        //结果
        long sum = 0L;
        //索引
        int index = 0;
        //循环
        while (index < nums.length) {
            //开始、结束
            int start = index;
            int end = index;
            //如果还有
            while (end + 1 < nums.length && nums[end + 1] == nums[start]) {
                //+1
                end++;
            }
            //叠加本次结果
            sum += count(start, end);
            //下一波
            index = end + 1;
        }
        //返回
        return sum;
    }

    //高斯算法
    private long count(int start, int end) {
        //长度
        long length = end - start + 1;
        //计算、转换
        long a = length + 1;
        long b = length / 2;
        long c = length % 2 == 0 ? 0 : ((length + 1) / 2);
        //计算最终结果
        return a * b + c;
    }

    public static void main(String[] args) {
        System.out.println(new Code3().extremumRatioSum(new int[]{2, 2, 5}));
    }

}

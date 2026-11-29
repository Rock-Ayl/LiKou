package normal59;

/**
 * 4121. 使数组中所有元素相等的最小成本
 * 第 529 场周赛
 * Q2
 * 同步题目状态
 * <p>
 * 1566
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个长度为 n 的整数数组 nums。
 * <p>
 * 你可以从以下操作中 任意 选择，执行 任意 次，顺序 任意。
 * <p>
 * 前缀操作：选择一个满足 0 < i < n - 1 的下标 i，将下标从 0 到 i - 1 的 所有 元素设为 nums[i]。该操作的成本为 i * nums[i]。
 * 后缀操作：选择一个满足 0 < i < n - 1 的下标 i，将下标从 i + 1 到 n - 1 的 所有 元素设为 nums[i]。该操作的成本为 (n - i - 1) * nums[i]。
 * 操作的成本根据 nums[i] 的 当前 值计算。所选前缀或后缀中的每个元素都计入成本，即使该元素已经等于 nums[i]。
 * <p>
 * 返回使 nums 中 所有 元素都相等所需的 最小总成本。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [1,2,3]
 * <p>
 * 输出： 4
 * <p>
 * 解释：
 * <p>
 * 以下是一种达到最小成本的操作序列：
 * <p>
 * nums	操作	i	修改后的 nums	成本
 * [1, 2, 3]	后缀	1	[1, 2, 2]	(3 - 1 - 1) * 2 = 2
 * [1, 2, 2]	前缀	1	[2, 2, 2]	1 * 2 = 2
 * 因此，总成本为 2 + 2 = 4。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [3,3,3,6,3,3]
 * <p>
 * 输出： 9
 * <p>
 * 解释：
 * <p>
 * 以下是一种达到最小成本的操作序列：
 * <p>
 * nums	操作	i	修改后的 nums	成本
 * [3, 3, 3, 6, 3, 3]	后缀	2	[3, 3, 3, 3, 3, 3]	(6 - 2 - 1) * 3 = 9
 * 因此，总成本为 9。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [3,4,4,5,4,4,3]
 * <p>
 * 输出： 20
 * <p>
 * 解释：
 * <p>
 * 以下是一种达到最小成本的操作序列：
 * <p>
 * nums	操作	i	修改后的 nums	成本
 * [3, 4, 4, 5, 4, 4, 3]	前缀	4	[4, 4, 4, 4, 4, 4, 3]	4 * 4 = 16
 * [4, 4, 4, 4, 4, 4, 3]	后缀	5	[4, 4, 4, 4, 4, 4, 4]	(7 - 5 - 1) * 4 = 4
 * 因此，总成本为 16 + 4 = 20。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 3 <= n == nums.length <= 105
 * 1 <= nums[i] <= 109
 *
 */
public class Code11 {

    public long minCost(int[] nums) {
        //结果
        long min = Long.MAX_VALUE;
        //初始化索引
        int leftIndex = 1;
        //如果相同
        while (leftIndex + 1 < nums.length && nums[leftIndex - 1] == nums[leftIndex] && nums[leftIndex + 1] == nums[leftIndex]) {
            //+1
            leftIndex++;
        }
        //如果全相同
        if (leftIndex + 1 == nums.length) {
            //过
            return 0;
        }
        //如果左边完全相同
        if (nums[leftIndex - 1] == nums[leftIndex]) {
            //更新最小
            min = Math.min(min, (long) (nums.length - leftIndex - 1) * nums[leftIndex++]);
        }
        //右边索引
        int rightIndex = nums.length - 2;
        //如果相同
        while (nums[rightIndex - 1] == nums[rightIndex] && nums[rightIndex + 1] == nums[rightIndex]) {
            //+1
            rightIndex--;
        }
        //如果右边完全相同
        if (nums[rightIndex + 1] == nums[rightIndex]) {
            //更新最小
            min = Math.min(min, (long) rightIndex * nums[rightIndex--]);
        }
        //索引
        int index = leftIndex;
        //循环
        while (index <= rightIndex) {
            //花费1
            long costB = (long) index * nums[index];
            //索引
            int sameIndex = index;
            //如果相同
            while (nums[sameIndex] == nums[sameIndex + 1]) {
                //+1
                sameIndex++;
            }
            //花费2
            long costA = ((long) (nums.length - sameIndex - 1)) * nums[sameIndex];
            //和
            long sum = costA + costB;
            //刷新最小结果
            min = Math.min(min, sum);
            //下一个
            index = sameIndex + 1;
        }
        //返回
        return min;
    }

    public static void main(String[] args) {
        //4
        //System.out.println("结果:" + new Code11().minCost(new int[]{1, 2, 3}));
        //9
        //System.out.println("结果:" + new Code11().minCost(new int[]{3, 3, 3, 6, 3, 3}));
        //20
        System.out.println("结果:" + new Code11().minCost(new int[]{3, 4, 4, 5, 4, 4, 3}));
    }

}

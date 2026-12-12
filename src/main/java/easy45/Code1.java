package easy45;

/**
 * 4134. K 步数组模拟
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个长度为 n 的整数数组 nums 和一个整数 k。
 * <p>
 * 初始时，updated 是 nums 的一个副本。
 * <p>
 * 每一步都根据 nums 修改 updated。对于每个下标 i，分别应用以下规则：
 * <p>
 * 如果 i > 0 且 nums[i] > nums[i - 1]，则将 updated[i] 加 1。
 * 如果 i < n - 1 且 nums[i] <= nums[i + 1]，则将 updated[i] 减 1。
 * 所有更新都 同时 进行，每一处的变化都仅根据当前数组 nums 中的值确定。
 * <p>
 * 计算出当前步骤的 updated 数组后，令 nums = updated，供下一步使用。
 * <p>
 * 返回 恰好 执行 k 步后的 nums。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [3,1,2,4,2], k = 1
 * <p>
 * 输出： [3,0,2,5,2]
 * <p>
 * 解释：
 * <p>
 * 初始时，updated = nums = [3, 1, 2, 4, 2]。第 1 步的更新如下：
 * <p>
 * i	nums[i]	nums[i] > nums[i - 1]	nums[i] <= nums[i + 1]	变化量	updated[i]
 * 0	3	无左侧相邻元素	False	0	3
 * 1	1	False	True	-1	0
 * 2	2	True	True	(+1) + (-1) = 0	2
 * 3	4	True	False	+1	5
 * 4	2	False	无右侧相邻元素	0	2
 * 第 1 步结束后，nums = updated = [3, 0, 2, 5, 2]。由于 k = 1，返回 [3, 0, 2, 5, 2]。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [1,1,2,2], k = 2
 * <p>
 * 输出： [-1,-1,2,2]
 * <p>
 * 解释：
 * <p>
 * 初始时，updated = nums = [1, 1, 2, 2]。第 1 步的更新如下：
 * <p>
 * i	nums[i]	nums[i] > nums[i - 1]	nums[i] <= nums[i + 1]	变化量	updated[i]
 * 0	1	无左侧相邻元素	True	-1	0
 * 1	1	False	True	-1	0
 * 2	2	True	True	(+1) + (-1) = 0	2
 * 3	2	False	无右侧相邻元素	0	2
 * 第 1 步结束后，nums = updated = [0, 0, 2, 2]。第 2 步的更新如下：
 * <p>
 * i	nums[i]	nums[i] > nums[i - 1]	nums[i] <= nums[i + 1]	变化量	updated[i]
 * 0	0	无左侧相邻元素	True	-1	-1
 * 1	0	False	True	-1	-1
 * 2	2	True	True	(+1) + (-1) = 0	2
 * 3	2	False	无右侧相邻元素	0	2
 * 第 2 步结束后，nums = updated = [-1, -1, 2, 2]。由于 k = 2，返回 [-1, -1, 2, 2]。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 2 <= n == nums.length <= 100
 * 1 <= nums[i] <= 100
 * 1 <= k <= 100
 *
 */
public class Code1 {

    public int[] simulateArray(int[] nums, int k) {
        //循环
        while (k-- > 0) {
            //下一个数组
            int[] updated = new int[nums.length];
            //更新
            for (int i = 0; i < nums.length; i++) {
                //默认
                updated[i] = nums[i];
                //如果+1
                if (i > 0 && nums[i] > nums[i - 1]) {
                    //执行
                    updated[i]++;
                }
                //如果-1
                if (i < nums.length - 1 && nums[i] <= nums[i + 1]) {
                    //执行
                    updated[i]--;
                }
            }
            //下一个
            nums = updated;
        }
        //返回
        return nums;
    }

    public static void main(String[] args) {
        int[] ints = new Code1().simulateArray(new int[]{3, 1, 2, 4, 2}, 1);
        System.out.println();
    }

}

package easy45;

/**
 * 2970. 统计移除递增子数组的数目 I
 * 算术评级: 2
 * 第 120 场双周赛
 * Q1
 * 同步题目状态
 * <p>
 * 1563
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个下标从 0 开始的 正 整数数组 nums 。
 * <p>
 * 如果 nums 的一个子数组满足：移除这个子数组后剩余元素 严格递增 ，那么我们称这个子数组为 移除递增 子数组。比方说，[5, 3, 4, 6, 7] 中的 [3, 4] 是一个移除递增子数组，因为移除该子数组后，[5, 3, 4, 6, 7] 变为 [5, 6, 7] ，是严格递增的。
 * <p>
 * 请你返回 nums 中 移除递增 子数组的总数目。
 * <p>
 * 注意 ，剩余元素为空的数组也视为是递增的。
 * <p>
 * 子数组 指的是一个数组中一段非空且连续的元素序列。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums = [1,2,3,4]
 * 输出：10
 * 解释：10 个移除递增子数组分别为：[1], [2], [3], [4], [1,2], [2,3], [3,4], [1,2,3], [2,3,4] 和 [1,2,3,4]。移除任意一个子数组后，剩余元素都是递增的。注意，空数组不是移除递增子数组。
 * 示例 2：
 * <p>
 * 输入：nums = [6,5,7,8]
 * 输出：7
 * 解释：7 个移除递增子数组分别为：[5], [6], [5,7], [6,5], [5,7,8], [6,5,7] 和 [6,5,7,8] 。
 * nums 中只有这 7 个移除递增子数组。
 * 示例 3：
 * <p>
 * 输入：nums = [8,7,6,6]
 * 输出：3
 * 解释：3 个移除递增子数组分别为：[8,7,6], [7,6,6] 和 [8,7,6,6] 。注意 [8,7] 不是移除递增子数组因为移除 [8,7] 后 nums 变为 [6,6] ，它不是严格递增的。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 50
 * 1 <= nums[i] <= 50
 */
public class Code3 {

    public int incremovableSubarrayCount(int[] nums) {

        /**
         * 正向
         */

        //递增数组
        int[] hitLeftToRightArr = new int[nums.length];
        //默认
        hitLeftToRightArr[0] = 1;
        //循环
        for (int i = 1; i < nums.length; i++) {
            //判断
            if (nums[i] > nums[i - 1]) {
                //+1
                hitLeftToRightArr[i] = hitLeftToRightArr[i - 1] + 1;
            } else {
                //默认
                hitLeftToRightArr[i] = 1;
            }
        }

        /**
         * 反向
         */

        //递增数组
        int[] hitRightToLeftArr = new int[nums.length];
        //默认
        hitRightToLeftArr[nums.length - 1] = 1;
        //循环
        for (int i = nums.length - 2; i >= 0; i--) {
            //判断
            if (nums[i] < nums[i + 1]) {
                //+1
                hitRightToLeftArr[i] = hitRightToLeftArr[i + 1] + 1;
            } else {
                //默认
                hitRightToLeftArr[i] = 1;
            }
        }

        /**
         * 计算结果
         */

        //结果
        int result = 0;
        //循环
        for (int start = 0; start < nums.length; start++) {
            //循环2
            for (int end = start; end < nums.length; end++) {
                //如果是
                if (isIncrease(nums, hitLeftToRightArr, hitRightToLeftArr, start, end)) {
                    //+1
                    result++;
                }
            }
        }
        //返回
        return result;
    }

    //判断本次范围是否满足条件
    private boolean isIncrease(int[] nums, int[] hitLeftToRightArr, int[] hitRightToLeftArr, int start, int end) {

        /**
         * 特殊情况
         */

        //特殊情况1
        if (start == 0 && end == nums.length - 1) {
            //是
            return true;
        }
        //特殊情况2
        if (start == 0) {
            //获取两个长度
            int count = nums.length - end - 1;
            int hitCount = hitRightToLeftArr[end + 1];
            //如果相同,则是
            return count == hitCount;
        }
        //特殊情况3
        if (end == nums.length - 1) {
            //获取两个长度
            int count = start;
            int hitCount = hitLeftToRightArr[start - 1];
            //如果相同,则是
            return count == hitCount;
        }

        /**
         * 通用情况
         */

        //分别获取
        int a = hitLeftToRightArr[start - 1];
        int b = hitRightToLeftArr[end + 1];
        int c = start;
        int d = nums.length - end - 1;
        //获取数字
        int num1 = nums[start - 1];
        int num2 = nums[end + 1];
        //判断是不是
        return a == c && b == d && num1 < num2;
    }

    public static void main(String[] args) {
        System.out.println(new Code3().incremovableSubarrayCount(new int[]{6, 5, 7, 8}));
    }

}

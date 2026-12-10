package normal59;

import java.util.Arrays;

/**
 * 4132. 重新排列有效前缀和
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums 和一个整数 k。
 * <p>
 * 如果 nums 的某个 重新排列 中，没有任何一个 前缀 和 等于 k，则称该重新排列是 有效 的。
 * <p>
 * 返回 nums 的 任意 一个有效重新排列。如果不存在有效的重新排列，则返回一个 空 数组。
 * <p>
 * 数组的 前缀 是指从数组开头开始并延伸到数组中任意位置的子数组。
 * <p>
 * 子数组 是数组中连续的 非空 元素序列。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: nums = [3,1,4,2], k = 5
 * <p>
 * 输出: [1,2,3,4]
 * <p>
 * 解释:
 * <p>
 * nums 的有效重新排列之一是 [1, 2, 3, 4]。
 * 该排列的前缀和分别为 1、3、6 和 10，其中没有一个等于 k = 5。
 * 示例 2:
 * <p>
 * 输入: nums = [1,2,3], k = 6
 * <p>
 * 输出: []
 * <p>
 * 解释:
 * <p>
 * nums 的所有元素之和为 6，因此无论如何重新排列，整个数组的前缀和始终为 6。
 * 因此，不存在有效的重新排列，答案为空数组。
 * <p>
 * <p>
 * 提示:
 * <p>
 * 1 <= nums.length <= 105
 * 1 <= nums[i] <= 109
 * 1 <= k <= 1014
 */
public class Code19 {

    public int[] rearrangeArray(int[] nums, long k) {

        /**
         * 基础check
         */

        //排序
        Arrays.sort(nums);
        //和
        long sum = 0;
        //索引
        int index = 0;
        //循环
        while (index < nums.length && sum < k) {
            //叠加本次,+1
            sum += nums[index++];
        }
        //如果不存在k
        if (sum != k) {
            //直接返回
            return nums;
        }
        //如果全部的和=k
        if (index == nums.length) {
            //无解
            return new int[]{};
        }

        /**
         * 寻找可以交换的更大的数字
         */

        //继续
        int index2 = index;
        //循环
        while (index2 < nums.length && nums[index2] == nums[index - 1]) {
            //+1
            index2++;
        }
        //如果找到了更大的数字
        if (index2 < nums.length) {
            //交换
            int temp = nums[index - 1];
            nums[index - 1] = nums[index2];
            nums[index2] = temp;
            //直接返回
            return nums;
        }

        /**
         * 判断是否无解
         */

        //如果只有一种数字
        if (nums[0] == nums[index - 1]) {
            //无解
            return new int[]{};
        }

        /**
         * 将最小的放最后,一定是对的
         */

        //最小的数字
        int temp = nums[0];
        //循环
        for (int i = 0; i < nums.length - 1; i++) {
            //向前移动
            nums[i] = nums[i + 1];
        }
        //将最小的数字放到最后
        nums[nums.length - 1] = temp;

        //返回
        return nums;
    }

    public static void main(String[] args) {
        int[] ints = new Code19().rearrangeArray(new int[]{3, 1, 4, 2}, 8);
        System.out.println();
    }

}

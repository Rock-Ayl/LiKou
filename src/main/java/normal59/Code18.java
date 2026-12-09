package normal59;

import java.util.HashMap;
import java.util.Map;

/**
 * 4136. 使数组变为回文数组的最少操作次数
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 你可以执行下述操作 任意 次（包括零次）：
 * <p>
 * 选择两个整数 x 和 y，将 nums 中所有值为 x 的元素替换为 y。
 * 返回将 nums 变成 回文数组 所需的 最少操作次数。
 * <p>
 * 如果一个数组从左到右和从右到左读取的结果相同，则称它为 回文数组。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [1,2,3,3,1,4]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 以下是一种将 nums 变成回文数组的操作序列：
 * <p>
 * 选择 x = 1 和 y = 4，将 nums 变为 [4, 2, 3, 3, 4, 4]。
 * 选择 x = 2 和 y = 4，将 nums 变为 [4, 4, 3, 3, 4, 4]，这是一个回文数组。
 * 示例 2：
 * <p>
 * 输入： nums = [1,2,3,4,5]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 以下是一种将 nums 变成回文数组的操作序列：
 * <p>
 * 选择 x = 1 和 y = 5，将 nums 变为 [5, 2, 3, 4, 5]。
 * 选择 x = 4 和 y = 2，将 nums 变为 [5, 2, 3, 2, 5]，这是一个回文数组。
 * 示例 3：
 * <p>
 * 输入： nums = [3,4,3]
 * <p>
 * 输出： 0
 * <p>
 * 解释：
 * <p>
 * nums 已经是一个回文数组。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 105
 * 1 <= nums[i] <= 109
 *
 */
public class Code18 {

    public int minOperations(int[] nums) {
        //并查集-分组map
        Map<Integer, Integer> groupMap = new HashMap<>();
        //双指针
        int left = 0;
        int right = nums.length - 1;
        //循环
        while (left < right) {
            //如果不相同
            if (nums[left] != nums[right]) {
                //关联分组
                findAndSet(groupMap, nums[left], nums[right]);
            }
            //下一步
            left++;
            right--;
        }
        //循环
        for (Integer num : groupMap.keySet()) {
            //获取其分组
            Integer group = groupMap.get(num);
            //如果分组不是root
            if (groupMap.get(group).equals(group) == false) {
                //关联分组
                findAndSet(groupMap, num, group);
            }
        }
        //统计
        Map<Integer, Integer> countMap = new HashMap<>();
        //循环
        for (Integer group : groupMap.values()) {
            //统计
            countMap.put(group, countMap.getOrDefault(group, 0) + 1);
        }
        //结果
        int result = 0;
        //循环
        for (Integer count : countMap.values()) {
            //叠加本次
            result += count - 1;
        }
        //返回
        return result;
    }

    //并查集-关联分组
    private void findAndSet(Map<Integer, Integer> groupMap, int num1, int num2) {

        //获取当前分组
        Integer group1 = groupMap.get(num1);
        Integer group2 = groupMap.get(num2);

        /**
         * 有空的情况
         */

        //如果都为空
        if (group1 == null && group2 == null) {
            //初始化新分组
            groupMap.put(num1, num1);
            groupMap.put(num2, num1);
            //过
            return;
        }
        //如果gourp1为空
        else if (group1 == null) {
            //同属于分组2
            groupMap.put(num1, group2);
            //过
            return;
        }
        //如果group2为空
        else if (group2 == null) {
            //同属于分组1
            groupMap.put(num2, group1);
            //过
            return;
        }

        /**
         * 没空的情况
         */

        //如果分组相同
        if (group1.equals(group2)) {
            //过
            return;
        }

        //到这里,属于都有分组,但分组不同的情况,合并分组
        findAndSetMergeGroup(groupMap, num1, num2);
    }

    //并查集-递归-合并分组
    private int findAndSetMergeGroup(Map<Integer, Integer> groupMap, int num1, int num2) {
        //获取当前分组
        int group1 = groupMap.get(num1);
        int group2 = groupMap.get(num2);
        //主分支
        int root;
        //如果是主分支
        if (group1 == num1) {
            //直接拿
            root = num1;
        } else {
            //递归
            root = findAndSetMergeGroup(groupMap, group1, num1);
        }
        //覆盖
        groupMap.put(num2, root);
        //如果分组不同
        if (group2 != num2) {
            //递归2的父级
            findAndSetMergeGroup(groupMap, root, group2);
        }
        //返回
        return root;
    }

    public static void main(String[] args) {
        System.out.println(new Code18().minOperations(new int[]{22, 93, 57, 6, 53, 47, 87, 93, 31, 57}));
    }

}

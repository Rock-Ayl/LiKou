package normal60;

/**
 * 2934. 最大化数组末位元素的最少操作次数
 * 算术评级: 6
 * 第 371 场周赛
 * Q3
 * 同步题目状态
 * <p>
 * 1803
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个下标从 0 开始的整数数组 nums1 和 nums2 ，这两个数组的长度都是 n 。
 * <p>
 * 你可以执行一系列 操作（可能不执行）。
 * <p>
 * 在每次操作中，你可以选择一个在范围 [0, n - 1] 内的下标 i ，并交换 nums1[i] 和 nums2[i] 的值。
 * <p>
 * 你的任务是找到满足以下条件所需的 最小 操作次数：
 * <p>
 * nums1[n - 1] 等于 nums1 中所有元素的 最大值 ，即 nums1[n - 1] = max(nums1[0], nums1[1], ..., nums1[n - 1]) 。
 * nums2[n - 1] 等于 nums2 中所有元素的 最大值 ，即 nums2[n - 1] = max(nums2[0], nums2[1], ..., nums2[n - 1]) 。
 * 以整数形式，表示并返回满足上述 全部 条件所需的 最小 操作次数，如果无法同时满足两个条件，则返回 -1 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：nums1 = [1,2,7]，nums2 = [4,5,3]
 * 输出：1
 * 解释：在这个示例中，可以选择下标 i = 2 执行一次操作。
 * 交换 nums1[2] 和 nums2[2] 的值，nums1 变为 [1,2,3] ，nums2 变为 [4,5,7] 。
 * 同时满足两个条件。
 * 可以证明，需要执行的最小操作次数为 1 。
 * 因此，答案是 1 。
 * 示例 2：
 * <p>
 * 输入：nums1 = [2,3,4,5,9]，nums2 = [8,8,4,4,4]
 * 输出：2
 * 解释：在这个示例中，可以执行以下操作：
 * 首先，选择下标 i = 4 执行操作。
 * 交换 nums1[4] 和 nums2[4] 的值，nums1 变为 [2,3,4,5,4] ，nums2 变为 [8,8,4,4,9] 。
 * 然后，选择下标 i = 3 执行操作。
 * 交换 nums1[3] 和 nums2[3] 的值，nums1 变为 [2,3,4,4,4] ，nums2 变为 [8,8,4,5,9] 。
 * 同时满足两个条件。
 * 可以证明，需要执行的最小操作次数为 2 。
 * 因此，答案是 2 。
 * 示例 3：
 * <p>
 * 输入：nums1 = [1,5,4]，nums2 = [2,5,3]
 * 输出：-1
 * 解释：在这个示例中，无法同时满足两个条件。
 * 因此，答案是 -1 。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= n == nums1.length == nums2.length <= 1000
 * 1 <= nums1[i] <= 109
 * 1 <= nums2[i] <= 109
 */
public class Code6 {

    public int minOperations(int[] nums1, int[] nums2) {
        //先克隆
        int[] clone1 = nums1.clone();
        int[] clone2 = nums2.clone();
        //直接执行
        int one = execute(clone1, clone2);
        //交换最后一位
        int temp = nums1[nums1.length - 1];
        nums1[nums1.length - 1] = nums2[nums2.length - 1];
        nums2[nums2.length - 1] = temp;
        //执行
        int two = execute(nums1, nums2);
        //返回
        return Math.min(one, two + 1);
    }

    public int execute(int[] nums1, int[] nums2) {
        //操作次数
        int count = 0;
        //大小值
        int big = Math.max(nums1[nums1.length - 1], nums2[nums2.length - 1]);
        int small = Math.min(nums1[nums1.length - 1], nums2[nums2.length - 1]);
        //1是否为大队列
        boolean num1Big = nums1[nums1.length - 1] == big;
        //循环
        for (int i = 0; i < nums1.length; i++) {
            //根据1是否为大队列
            if (num1Big) {
                //如果不需要交换
                if (nums1[i] <= big && nums2[i] <= small) {
                    //本轮过
                    continue;
                }
                //交换
                int temp = nums1[i];
                nums1[i] = nums2[i];
                nums2[i] = temp;
                //+1
                count++;
                //如果不行
                if (nums1[i] > big || nums2[i] > small) {
                    //直接返回
                    return -1;
                }
            } else {
                //如果不需要交换
                if (nums2[i] <= big && nums1[i] <= small) {
                    //本轮过
                    continue;
                }
                //交换
                int temp = nums2[i];
                nums2[i] = nums1[i];
                nums1[i] = temp;
                //+1
                count++;
                //如果不行
                if (nums2[i] > big || nums1[i] > small) {
                    //直接返回
                    return -1;
                }
            }
        }
        //返回
        return Math.min(count, nums2.length - count);
    }

    public static void main(String[] args) {
        //System.out.println(new Code6().minOperations(new int[]{2, 3, 4, 5, 9}, new int[]{8, 8, 4, 4, 4}));
        //[8,6,6,6,7,8],[5,8,8,8,7,7]
        System.out.println(new Code6().minOperations(new int[]{8, 6, 6, 6, 7, 8}, new int[]{5, 8, 8, 8, 7, 7}));
    }

}

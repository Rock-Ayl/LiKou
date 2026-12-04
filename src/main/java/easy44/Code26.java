package easy44;

import java.util.HashSet;
import java.util.Set;

/**
 * 4125. 找出镜像例外
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 如果将 nums 中某个整数的各位数字反转（忽略反转后的前导零）后，得到的整数不在 nums 中，那么该整数是一个 镜像例外。
 * <p>
 * 返回镜像例外的 值。如果不存在镜像例外，则返回 -1。
 * <p>
 * 题目保证，在 nums 中至多有一个值是镜像异常的，即使该值出现多次。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [19,18,18,18,91]
 * <p>
 * 输出： 18
 * <p>
 * 解释：
 * <p>
 * nums 中不同的整数有 18、19 和 91。
 * 19 反转后得到 91，91 在 nums 中。
 * 91 反转后得到 19，19 在 nums 中。
 * 18 反转后得到 81，81 不在 nums 中。
 * 因此，18 是镜像例外。
 * 示例 2：
 * <p>
 * 输入： nums = [7]
 * <p>
 * 输出： -1
 * <p>
 * 解释：
 * <p>
 * 7 反转后仍为 7，7 在 nums 中。
 * 因此，不存在镜像例外，返回 -1。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 100
 * 1 <= nums[i] <= 100
 * 题目保证，按 不同的值 计，nums 中 至多 有一个镜像例外。
 */
public class Code26 {

    public int findMirrorException(int[] nums) {
        //缓存
        Set<Integer> set = new HashSet<>();
        //循环
        for (int num : nums) {
            //记录
            set.add(num);
        }
        //循环2
        for (int num : nums) {
            //翻转,如果不存在
            if (set.contains(reverse(num)) == false) {
                //返回
                return num;
            }
        }
        //默认
        return -1;
    }

    //翻转
    private int reverse(int num) {
        //结果
        int result = 0;
        //循环
        while (num != 0) {
            //取余
            result = result * 10 + num % 10;
            //除10
            num /= 10;
        }
        //返回结果
        return result;
    }

    public static void main(String[] args) {
        //测试
        Code26 code26 = new Code26();
        int[] nums = {19, 18, 18, 18, 91};
        int result = code26.findMirrorException(nums);
        System.out.println(result);
    }

}

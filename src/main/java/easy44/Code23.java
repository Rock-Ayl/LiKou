package easy44;

/**
 * 4120. 统计优势元素的数量
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个整数数组 nums。
 * <p>
 * 如果 nums 中的某个元素 大于或等于 其相邻元素的平均值，则称它为 优势 元素。
 * <p>
 * nums[i] 的相邻元素是 nums[i - 1] 和 nums[i + 1]，仅在对应下标存在时计入。
 * <p>
 * 没有相邻元素的单个元素视为 优势 元素。
 * <p>
 * 返回 nums 中 优势 元素的数量。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： nums = [1,10,2]
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * 对于 nums[0] = 1，它唯一的相邻元素是 10。由于 1 < 10，它不是优势元素。
 * 对于 nums[1] = 10，它的相邻元素是 1 和 2，平均值为 (1 + 2) / 2 = 1.5。由于 10 > 1.5，它是优势元素。
 * 对于 nums[2] = 2，它唯一的相邻元素是 10。由于 2 < 10，它不是优势元素。
 * 因此，答案是 1。
 * <p>
 * 示例 2：
 * <p>
 * 输入： nums = [6,4,2]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 对于 nums[0] = 6，它唯一的相邻元素是 4。由于 6 > 4，它是优势元素。
 * 对于 nums[1] = 4，它的相邻元素是 6 和 2，平均值为 (6 + 2) / 2 = 4。由于 4 = 4，它是优势元素。
 * 对于 nums[2] = 2，它唯一的相邻元素是 4。由于 2 < 4，它不是优势元素。
 * 因此，答案是 2。
 * <p>
 * 示例 3：
 * <p>
 * 输入： nums = [7]
 * <p>
 * 输出： 1
 * <p>
 * 解释：
 * <p>
 * 对于 nums[0] = 7，它没有相邻元素，因此它是优势元素。
 * 因此，答案是 1。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= nums.length <= 100
 * 1 <= nums[i] <= 100
 */
public class Code23 {

    public int countDominantElements(int[] nums) {
        //特殊
        if (nums.length == 1) {
            //返回
            return 1;
        }
        //结果
        int count = 0;
        //如果是
        if (nums[0] >= nums[1]) {
            //+1
            count++;
        }
        //如果是
        if (nums[nums.length - 1] >= nums[nums.length - 2]) {
            //+1
            count++;
        }
        //循环
        for (int i = 1; i < nums.length - 1; i++) {
            //如果是
            if (nums[i] * 2 >= (nums[i - 1] + nums[i + 1])) {
                //+1
                count++;
            }
        }
        //返回
        return count;
    }

    public static void main(String[] args) {
        System.out.println(new Code23().countDominantElements(new int[]{96, 75, 55}));
    }

}

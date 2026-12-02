package normal59;

/**
 * 2380. 二进制字符串重新安排顺序需要的时间
 * 尝试过
 * 算术评级: 3
 * 第 85 场双周赛
 * Q2
 * 同步题目状态
 * <p>
 * 1481
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个二进制字符串 s 。
 * <p>
 * 在一秒之中，所有 子字符串 "01" 同时 被替换成 "10" 。这个过程持续进行到没有 "01" 存在。
 * <p>
 * 请你返回完成这个过程所需要的秒数。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：s = "0110101"
 * 输出：4
 * 解释：
 * 一秒后，s 变成 "1011010" 。
 * 再过 1 秒后，s 变成 "1101100" 。
 * 第三秒过后，s 变成 "1110100" 。
 * 第四秒后，s 变成 "1111000" 。
 * 此时没有 "01" 存在，整个过程花费 4 秒。
 * 所以我们返回 4 。
 * 示例 2：
 * <p>
 * 输入：s = "11100"
 * 输出：0
 * 解释：
 * s 中没有 "01" 存在，整个过程花费 0 秒。
 * 所以我们返回 0 。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= s.length <= 1000
 * s[i] 要么是 '0' ，要么是 '1' 。
 * <p>
 * <p>
 * 进阶：
 * <p>
 * 你能以 O(n) 的时间复杂度解决这个问题吗？
 */
public class Code13 {

    public int secondsToRemoveOccurrences(String s) {
        //次数
        int count = 0;
        //字符串
        StringBuilder str = new StringBuilder();
        //索引
        int index = 0;
        //循环
        while (index < s.length()) {
            //如果是01
            if (index + 1 < s.length() && s.charAt(index) == '0' && s.charAt(index + 1) == '1') {
                //+1
                count++;
                //替换
                str.append("10");
                //+2
                index += 2;
            } else {
                //添加
                str.append(s.charAt(index));
                //+1
                index++;
            }
        }
        //如果是
        if (count == 0) {
            //到头了
            return 0;
        }
        //返回次数
        return secondsToRemoveOccurrences(str.toString()) + 1;
    }

    public static void main(String[] args) {
        System.out.println(new Code13().star("0110101"));
    }

    public int star(String s) {
        //结果
        int result = 0;
        //前置0计数器
        int pre0 = 0;
        //循环
        for (int i = 0; i < s.length(); i++) {
            //如果当前=0
            if (s.charAt(i) == '0') {
                //+1
                pre0++;
            } else if (pre0 > 0) {
                //前面有 0 的时候才会移动
                result = Math.max(result + 1, pre0);
            }
        }
        //返回结果
        return result;
    }

}

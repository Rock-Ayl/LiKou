package normal59;

/**
 * 1545. 找出第 N 个二进制字符串中的第 K 位
 * 算术评级: 5
 * 第 201 场周赛
 * Q2
 * 同步题目状态
 * <p>
 * 1479
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个正整数 n 和 k，二进制字符串  Sn 的形成规则如下：
 * <p>
 * S1 = "0"
 * 当 i > 1 时，Si = Si-1 + "1" + reverse(invert(Si-1))
 * 其中 + 表示串联操作，reverse(x) 返回反转 x 后得到的字符串，而 invert(x) 则会翻转 x 中的每一位（0 变为 1，而 1 变为 0）。
 * <p>
 * 例如，符合上述描述的序列的前 4 个字符串依次是：
 * <p>
 * S1 = "0"
 * S2 = "011"
 * S3 = "0111001"
 * S4 = "011100110110001"
 * 请你返回  Sn 的 第 k 位字符 ，题目数据保证 k 一定在 Sn 长度范围以内。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：n = 3, k = 1
 * 输出："0"
 * 解释：S3 为 "0111001"，其第 1 位为 "0" 。
 * 示例 2：
 * <p>
 * 输入：n = 4, k = 11
 * 输出："1"
 * 解释：S4 为 "011100110110001"，其第 11 位为 "1" 。
 * 示例 3：
 * <p>
 * 输入：n = 1, k = 1
 * 输出："0"
 * 示例 4：
 * <p>
 * 输入：n = 2, k = 3
 * 输出："1"
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= n <= 20
 * 1 <= k <= 2n - 1
 */
public class Code8 {

    public char findKthBit(int n, int k) {
        //字符串
        StringBuilder str = new StringBuilder("0");
        //循环
        while (--n > 0) {
            //先计算右边
            StringBuilder right = invert(str).reverse();
            //下一个
            str.append("1").append(right);
        }
        //返回
        return str.charAt(k - 1);
    }

    private StringBuilder invert(StringBuilder str) {
        //新
        StringBuilder result = new StringBuilder();
        //循环
        for (int i = 0; i < str.length(); i++) {
            //判断
            if (str.charAt(i) == '0') {
                //组装
                result.append("1");
            } else {
                //组装
                result.append("0");
            }
        }
        //返回
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new Code8().findKthBit(4, 11));
    }

}

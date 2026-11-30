package normal59;

/**
 * 4126. 统计有效的 K 距离字符串数目
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个整数 n 和 k。
 * <p>
 * 对于一个由小写英文字母组成、长度为 n 的字符串 s，如果对于每个满足 0 <= i < n - k 的下标 i，s[i] 和 s[i + k] 都 不同，则称 s 是 有效 字符串。
 * <p>
 * 返回长度为 n 的有效字符串的 数量 对 109 + 7 取模 的结果。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： n = 3, k = 1
 * <p>
 * 输出： 16250
 * <p>
 * 解释：
 * <p>
 * 下标 0 处可以选择从 'a' 到 'z' 的任意字母，共有 26 种选择。
 * 下标 1 处可以选择从 'a' 到 'z' 中除下标 0 处字符以外的任意字母，共有 25 种选择。
 * 下标 2 处可以选择从 'a' 到 'z' 中除下标 1 处字符以外的任意字母，共有 25 种选择。
 * 有效字符串的总数为 26 * 25 * 25 = 16250。
 * 示例 2：
 * <p>
 * 输入： n = 3, k = 2
 * <p>
 * 输出： 16900
 * <p>
 * 解释：
 * <p>
 * 下标 0 处可以选择从 'a' 到 'z' 的任意字母，共有 26 种选择。
 * 下标 1 处可以选择从 'a' 到 'z' 的任意字母，共有 26 种选择。
 * 下标 2 处的字符必须与下标 0 处的字符不同，因此共有 25 种选择。
 * 有效字符串的总数为 26 * 26 * 25 = 16900。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 2 <= n <= 105
 * 1 <= k < n
 *
 */
public class Code12 {

    public int countValidStrings(int n, int k) {
        //结果
        long sum = 26L;
        //循环
        for (int i = 1; i < n; i++) {
            //如果还有距离
            if (k-- > 1) {
                //选择26
                sum = sum * 26 % 1000000007;
            } else {
                //选择25
                sum = sum * 25 % 1000000007;
            }
        }
        //返回
        return (int) sum;
    }

    public static void main(String[] args) {
        System.out.println(new Code12().countValidStrings(3, 2));
        System.out.println(new Code12().countValidStrings(3, 1));
    }

}

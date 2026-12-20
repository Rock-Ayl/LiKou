package easy45;

/**
 * 4148. 字符总分
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 给你两个字符串 word 和 chars，以及一个与 chars 长度相同的整数数组 limits。
 * <p>
 * 对于每个下标 i，chars[i] 在 word 中的前 limits[i] 次 出现 各得 1 分。
 * <p>
 * 此后，chars[i] 每次出现得 0 分。word 中未出现在 chars 中的字符也各得 0 分。
 * <p>
 * 返回 word 的 总分，即其中所有字符的得分之和。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： word = "aabbc", chars = "abc", limits = [2,1,3]
 * <p>
 * 输出： 4
 * <p>
 * 解释：
 * <p>
 * 'a' 出现了两次，每次得 1 分。
 * 'b' 第一次出现得 1 分，第二次出现得 0 分。
 * 'c' 只出现了一次，得 1 分。
 * 因此，总分为 2 + 1 + 1 = 4。
 * <p>
 * 示例 2：
 * <p>
 * 输入： word = "aba", chars = "abc", limits = [1,2,5]
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 'a' 第一次出现得 1 分，第二次出现得 0 分。
 * 'b' 只出现了一次，得 1 分。
 * 'c' 未在 word 中出现，因此得 0 分。
 * 因此，总分为 1 + 1 + 0 = 2。
 * <p>
 * 示例 3：
 * <p>
 * 输入： word = "leetcode", chars = "etc", limits = [2,1,2]
 * <p>
 * 输出： 4
 * <p>
 * 解释：
 * <p>
 * 'e' 前两次出现各得 1 分，第三次出现得 0 分。
 * 't' 只出现了一次，得 1 分。
 * 'c' 只出现了一次，得 1 分。
 * 其余字符（'l'、'o'、'd'）均未出现在 chars 中，因此各得 0 分。
 * 因此，总分为 2 + 1 + 1 = 4。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= word.length <= 100
 * 1 <= chars.length == limits.length <= 26
 * 1 <= limits[i] <= 100
 * word 和 chars 仅由小写英文字母组成。
 * chars 中的所有字符互不相同。
 *
 */
public class Code6 {

    public int calculateScore(String word, String chars, int[] limits) {
        //数组
        int[] arr = new int[26];
        //循环
        for (int i = 0; i < chars.length(); i++) {
            //当前字符
            int letter = chars.charAt(i) - 'a';
            //计数器
            arr[letter] = limits[i];
        }
        //和
        int sum = 0;
        //循环
        for (int i = 0; i < word.length(); i++) {
            //当前字符
            int letter = word.charAt(i) - 'a';
            //计数器
            if (--arr[letter] >= 0) {
                //+1
                sum++;
            }
        }
        //返回
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(new Code6().calculateScore("aabbc", "abc", new int[]{2, 1, 3}));
    }

}

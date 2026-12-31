package normal60;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 4154. 两个字符串的排列差 II
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个长度相同的字符串 s 和 t，仅由小写英文字母组成，其中 t 是 s 的一个 字母异位词。
 * <p>
 * 如果 s 的每个下标 i 都与 t 中 恰好一个 下标 j 配对，满足 s[i] == t[j]，且 t 的每个下标都 恰好使用一次，则称该配对是 有效的。
 * <p>
 * 一个配对的排列差是所有配对 (i, j) 的 |i - j| 之和，其中 |i - j| 表示 i 和 j 的 绝对 差。
 * <p>
 * 返回所有有效配对中 最小 的 排列差。
 * <p>
 * 如果字符串 t 可以由字符串 s 重新排列字符得到，且每个原始字符都 恰好使用一次，则称 t 是 s 的 字母异位词。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： s = "abc", t = "bac"
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 每个字符恰好出现一次，因此只有一种配对方式：
 * <p>
 * 字符	在 s 中的下标	在 t 中的下标	选择的配对	代价
 * 'a'	0	1	(0, 1)	|0 - 1| = 1
 * 'b'	1	0	(1, 0)	|1 - 0| = 1
 * 'c'	2	2	(2, 2)	|2 - 2| = 0
 * 排列差为 1 + 1 + 0 = 2。
 * <p>
 * 示例 2：
 * <p>
 * 输入： s = "aab", t = "aba"
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 字符 'a' 出现两次，因此它的两次出现有两种配对方式。最优配对如下：
 * <p>
 * 字符	在 s 中的下标	在 t 中的下标	选择的配对	代价
 * 'a'	0, 1	0, 2	(0, 0), (1, 2)	|0 - 0| + |1 - 2| = 1
 * 'b'	2	1	(2, 1)	|2 - 1| = 1
 * 最小排列差为 1 + 1 = 2。
 * <p>
 * 示例 3：
 * <p>
 * 输入： s = "abba", t = "baab"
 * <p>
 * 输出： 4
 * <p>
 * 解释：
 * <p>
 * 两个字符都各出现两次，因此每个字符都有两种配对方式。最优配对如下：
 * <p>
 * 字符	在 s 中的下标	在 t 中的下标	选择的配对	代价
 * 'a'	0, 3	1, 2	(0, 1), (3, 2)	|0 - 1| + |3 - 2| = 2
 * 'b'	1, 2	0, 3	(1, 0), (2, 3)	|1 - 0| + |2 - 3| = 2
 * 最小排列差为 2 + 2 = 4。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= s.length == t.length <= 5 * 105
 * s 和 t 仅由小写英文字母组成。
 * t 是 s 的字母异位词。
 */
public class Code7 {

    public long findPermutationDifference(String s, String t) {
        //缓存
        Map<Character, List<Integer>> map = new HashMap<>();
        //循环
        for (int i = 0; i < s.length(); i++) {
            //当前字符
            Character letter = s.charAt(i);
            //当前字符的下标
            List<Integer> list = map.getOrDefault(letter, new ArrayList<>());
            //记录索引
            list.add(i);
            //记录缓存
            map.put(letter, list);
        }
        //结果
        long result = 0L;
        //字符索引
        int[] indexArr = new int[123];
        //循环
        for (int i = 0; i < t.length(); i++) {
            //获取当前字符
            Character letter = t.charAt(i);
            //当前字符的下标
            List<Integer> list = map.getOrDefault(letter, new ArrayList<>());
            //另一个字符的索引
            int index = list.get(indexArr[letter]++);
            //本次结果
            long way = Math.abs(i - index);
            //结果
            result += way;
        }
        //结果
        return result;
    }

    public static void main(String[] args) {
        System.out.println(new Code7().findPermutationDifference("abba", "baab"));
    }

}

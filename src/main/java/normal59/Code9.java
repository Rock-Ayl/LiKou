package normal59;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 3722. 反转后字典序最小的字符串
 * 算术评级: 3
 * 第 168 场双周赛
 * Q1
 * 同步题目状态
 * <p>
 * 1414
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个由小写英文字母组成的、长度为 n 的字符串 s。
 * <p>
 * 你 必须执行 恰好 一次操作：选择一个整数 k，满足 1 <= k <= n，然后执行以下两个选项之一：
 * <p>
 * 反转 s 的 前 k 个字符，或
 * 反转 s 的 后 k 个字符。
 * 返回在 恰好 执行一次此类操作后可以获得的 字典序最小 的字符串。
 * <p>
 * 如果字符串 a 和字符串 b 在第一个不同的位置上，a 中的字母在字母表中比 b 中对应的字母出现得更早，则称字符串 a 字典序小于 字符串 b。如果前 min(a.length, b.length) 个字符都相同，则较短的字符串字典序较小。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: s = "dcab"
 * <p>
 * 输出: "acdb"
 * <p>
 * 解释:
 * <p>
 * 选择 k = 3，反转前 3 个字符。
 * 将 "dca" 反转为 "acd"，得到的字符串 s = "acdb"，这是可获得的字典序最小的字符串。
 * 示例 2:
 * <p>
 * 输入: s = "abba"
 * <p>
 * 输出: "aabb"
 * <p>
 * 解释:
 * <p>
 * 选择 k = 3，反转后 3 个字符。
 * 将 "bba" 反转为 "abb"，得到的字符串是 "aabb"，这是可获得的字典序最小的字符串。
 * 示例 3:
 * <p>
 * 输入: s = "zxy"
 * <p>
 * 输出: "xzy"
 * <p>
 * 解释:
 * <p>
 * 选择 k = 2，反转前 2 个字符。
 * 将 "zx" 反转为 "xz"，得到的字符串是 "xzy"，这是可获得的字典序最小的字符串。
 * <p>
 * <p>
 * 提示:
 * <p>
 * 1 <= n == s.length <= 1000
 * s 由小写英文字母组成。
 */
public class Code9 {

    public String lexSmallest(String s) {
        //列表
        List<String> list = new ArrayList<>();
        //默认
        list.add(s);
        //循环
        for (int i = 1; i < s.length(); i++) {
            //左右
            StringBuilder left = new StringBuilder(s.substring(0, i + 1)).reverse();
            String right = s.substring(i + 1, s.length());
            //添加
            list.add(left.append(right).toString());
        }
        //循环2
        for (int i = s.length() - 2; i >= 0; i--) {
            //左右
            StringBuilder right = new StringBuilder(s.substring(i, s.length())).reverse();
            StringBuilder left = new StringBuilder(s.substring(0, i));
            //添加
            list.add(left.append(right).toString());
        }
        //排序
        Collections.sort(list);
        //返回
        return list.get(0);
    }

    public static void main(String[] args) {
        System.out.println(new Code9().lexSmallest("kmko"));
    }

}

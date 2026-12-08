package normal59;

/**
 * 4131. 解密消息
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个字符串 s，表示一条由一个或多个标记（token）组成的加密消息。
 * <p>
 * 每个标记均由小写英文字母组成，后面紧跟一个 '#' 和一个表示其加密密钥的整数。标记之间用单个空格分隔。
 * <p>
 * 要 解密 一个标记，将每个字母向 前 移动其密钥所指定的位数。字母表是循环的，因此将 'a' 向前移动一位会得到 'z'。
 * <p>
 * 返回 解密后的消息 ，其中密钥已被移除，解密后的单词保持原有顺序，并用单个空格分隔。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: s = "abc#1"
 * <p>
 * 输出: "zab"
 * <p>
 * 解释:
 * <p>
 * 标记 "abc#1" 的密钥为 1，因此每个字母都向前移动一位。
 * 字母 'a' 循环到 'z'，而 'b' 和 'c' 分别变成 'a' 和 'b'。
 * 因此，解密后的消息是 "zab"。
 * 示例 2:
 * <p>
 * 输入: s = "az#2 bcd#27"
 * <p>
 * 输出: "yx abc"
 * <p>
 * 解释:
 * <p>
 * 标记 "az#2" 的密钥为 2，因此其字母向前移动两位，变成 "yx"。
 * 标记 "bcd#27" 的密钥为 27，这等同于向前移动一位。其字母变成 "abc"。
 * 因此，解密后的消息是 "yx abc"。
 * <p>
 * <p>
 * 提示:
 * <p>
 * 1 <= s.length <= 105
 * s 由小写英文字母、'#'、数字和空格组成。
 * 标记之间恰好由一个空格分隔，且不含前导或尾随空格。
 * 每个标记包含一个或多个小写英文字母，后面紧跟 '#' 以及一个在 [1, 109] 范围内的整数（不含前导零）。
 */
public class Code17 {

    public String decryptMessage(String s) {
        //解密结果
        StringBuilder str = new StringBuilder();
        //索引
        int index = 0;
        //循环
        while (index < s.length()) {
            //如果是空格
            if (s.charAt(index) == ' ') {
                //添加空格
                str.append(' ');
                //+1
                index++;
                //本轮过
                continue;
            }
            //开始、结束
            int start = index;
            int end = index;
            //如果不是结束标记#
            while (s.charAt(end) != '#') {
                //+1
                end++;
            }
            //中间(#的位置)
            int mid = end;
            //寻找结尾 or 空格
            while (end + 1 < s.length() && s.charAt(end + 1) != ' ') {
                //+1
                end++;
            }
            //解密本次并组装
            str.append(decrypt(s, start, end, mid));
            //下一个
            index = end + 1;
        }
        //返回解密结果
        return str.toString();
    }

    //解密
    private StringBuilder decrypt(String s, int start, int end, int mid) {
        //解析数字,并删除循环
        int num = Integer.parseInt(s.substring(mid + 1, end + 1)) % 26;
        //解密结果
        StringBuilder str = new StringBuilder();
        //循环
        for (int i = start; i < mid; i++) {
            //原始字符
            char letter = s.charAt(i);
            //新字符平移
            char nextLetter = (char) (letter - num);
            //如果小于a
            if (nextLetter < 'a') {
                //+26
                nextLetter += 26;
            }
            //解密
            str.append(nextLetter);
        }
        //返回解密结果
        return str;
    }

    public static void main(String[] args) {
        System.out.println(new Code17().decryptMessage("az#2 bcd#27"));
    }

}

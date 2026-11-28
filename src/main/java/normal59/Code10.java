package normal59;

/**
 * 481. 神奇字符串
 * 算术评级: 5
 * 同步题目状态
 * <p>
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 神奇字符串 s 仅由 '1' 和 '2' 组成，并需要遵守下面的规则：
 * <p>
 * 将连续相同字符组 '1' 和 '2' 长度的序列连接起来会生成字符串 s 本身。
 * s 的前几个元素是 s = "1221121221221121122……" 。如果将 s 中连续的若干 1 和 2 进行分组，可以得到 "1 22 11 2 1 22 1 22 11 2 11 22 ......" 。每组中 1 或者 2 的出现次数分别是 "1 2 2 1 1 2 1 2 2 1 2 2 ......" 。上面的出现次数正是 s 自身。
 * <p>
 * 给你一个整数 n ，返回在神奇字符串 s 的前 n 个数字中 1 的数目。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：n = 6
 * 输出：3
 * 解释：神奇字符串 s 的前 6 个元素是 “122112”，它包含三个 1，因此返回 3 。
 * 示例 2：
 * <p>
 * 输入：n = 1
 * 输出：1
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= n <= 105
 */
public class Code10 {

    public int magicalString(int n) {
        //特殊情况
        if (n == 0) {
            //返回
            return 0;
        }
        //特殊情况
        if (n < 3) {
            //返回
            return 1;
        }
        //1的数量
        int oneCount = 1;
        //长度
        int length = 3;
        //接下来打印的
        int print = 1;
        //接下来打印的数量
        int printCount = 2;
        //字符串
        int[] arr = new int[n];
        //初始化
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 2;
        //读取位置
        int index = 2;
        //循环
        while (length < n) {
            //如果还有
            if (printCount > 0) {
                //打印
                printCount--;
                arr[length] = print;
                oneCount += (print == 1 ? 1 : 0);
                length++;
                //本轮过
                continue;
            }
            //对应数量
            printCount = arr[index++];
            //对应打印
            print = 3 - print;
        }
        //返回
        return oneCount;
    }

    public static void main(String[] args) {
        //12211211
        //12211212
        System.out.println(new Code10().magicalString(7));
    }

}

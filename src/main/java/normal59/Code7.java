package normal59;

/**
 * 4117. 求和操作以后的最小极差
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你三个整数 a、b 和 c。
 * <p>
 * 你可以执行以下操作 任意 次（包括零次）：
 * <p>
 * 选择三个整数中的一个，并将其 替换 为另外两个整数之和。另外两个整数保持不变。
 * 三个整数的 极差 定义为 最大值 与 最小值 之差。
 * <p>
 * 返回执行任意次操作后可以得到的 最小极差。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： a = 9, b = 2, c = 5
 * <p>
 * 输出： 5
 * <p>
 * 解释：
 * <p>
 * 一种得到最小极差的操作序列如下：
 * <p>
 * 将 a 设为 b + c = 2 + 5 = 7。此时三个整数为 a = 7，b = 2，c = 5。
 * 三个整数的极差为 max(7, 2, 5) - min(7, 2, 5) = 7 - 2 = 5。
 * 示例 2：
 * <p>
 * 输入： a = 5, b = 7, c = 6
 * <p>
 * 输出： 2
 * <p>
 * 解释：
 * <p>
 * 不执行任何操作，三个整数的极差为 max(5, 7, 6) - min(5, 7, 6) = 7 - 5 = 2。
 * <p>
 * 示例 3：
 * <p>
 * 输入： a = 3, b = 3, c = 3
 * <p>
 * 输出： 0
 * <p>
 * 解释：
 * <p>
 * 不执行任何操作，三个整数的极差为 max(3, 3, 3) - min(3, 3, 3) = 3 - 3 = 0。
 * <p>
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= a, b, c <= 100
 */
public class Code7 {

    public int minRange(int a, int b, int c) {
        //四种情况
        return Math.min(
                Math.min(
                        count(a, b, a + b),
                        count(a, a + c, c)),
                Math.min(
                        count(b, c, b + c),
                        count(a, b, c)
                ));
    }

    //单次情况
    private int count(int a, int b, int c) {
        //最大最小
        int max = Math.max(Math.max(a, b), c);
        int min = Math.min(Math.min(a, b), c);
        //返回
        return max - min;
    }

    public static void main(String[] args) {
        System.out.println(new Code7().minRange(2, 5, 9));
    }

}

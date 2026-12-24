package easy45;

/**
 * LCR 072. x 的平方根
 * 同步题目状态
 * <p>
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定一个非负整数 x ，计算并返回 x 的平方根，即实现 int sqrt(int x) 函数。
 * <p>
 * 正数的平方根有两个，只输出其中的正数平方根。
 * <p>
 * 如果平方根不是整数，输出只保留整数的部分，小数部分将被舍去。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入: x = 4
 * 输出: 2
 * 示例 2：
 * <p>
 * 输入: x = 8
 * 输出: 2
 * 解释: 8 的平方根是 2.82842...，由于小数部分将被舍去，所以返回 2
 * <p>
 * <p>
 * 提示：
 * <p>
 * 0 <= x <= 231 - 1
 * <p>
 * <p>
 * 注意：本题与主站 69 题相同：  https://leetcode.cn/problems/sqrtx/
 */
public class Code8 {

    public int mySqrt(int x) {
        //特殊
        if (x == 1) {
            //过
            return 1;
        }
        //特殊
        if (x == 0) {
            //过
            return 0;
        }
        //实现
        return sqrt(x, 1, x);
    }

    //递归实现
    private int sqrt(int x, int start, int end) {
        //如果到头了
        if (start + 1 >= end) {
            //如果是目标
            if (end * end <= x) {
                //返回
                return end;
            } else {
                //返回
                return start;
            }
        }
        //中间数
        int mid = start + (end - start) / 2;
        //相乘
        long target = (long) mid * mid;
        long target2 = ((long) mid + 1) * (mid + 1);
        //如果是
        if (target == x) {
            //直接返回
            return mid;
        }
        //如果是目标
        if (target < x && target2 > x) {
            //返回
            return mid;
        }
        //两种情况
        if (target > x) {
            //递归
            return sqrt(x, start, mid - 1);
        } else {
            //递归
            return sqrt(x, mid + 1, end);
        }
    }

    public static void main(String[] args) {
        System.out.println(new Code8().mySqrt(2147395599));
    }

}

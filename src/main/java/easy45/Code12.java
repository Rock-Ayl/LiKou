package easy45;

import java.math.BigDecimal;

/**
 * 面试题 16.05. 阶乘尾数
 * 同步题目状态
 * <p>
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 设计一个算法，算出 n 阶乘有多少个尾随零。
 * <p>
 * 示例 1：
 * <p>
 * 输入：3
 * 输出：0
 * 解释：3! = 6, 尾数中没有零。
 * 示例 2：
 * <p>
 * 输入：5
 * 输出：1
 * 解释：5! = 120, 尾数中有 1 个零.
 * 说明: 你算法的时间复杂度应为 O(log n) 。
 */
public class Code12 {

    //规律(n/5+n/25+n/125+...)
    public int trailingZeroes(int n) {
        //结果
        int sum = 0;
        //数字
        long num = 5;
        //如果还有
        while (n >= num) {
            //叠加
            sum += n / num;
            //下一个
            num *= 5;
        }
        //返回
        return sum;
    }

    public static void main(String[] args) {
        int num = 6;
        //print(num);
        System.out.println(new Code12().trailingZeroes(num));;
    }

    private static void print(int n) {
        //索引
        int index = 1;
        //结果
        BigDecimal sum = BigDecimal.valueOf(1);
        //循环
        for (int i = 1; i <= n; i++) {
            //本次
            sum = sum.multiply(BigDecimal.valueOf(i));
            //技术粗
            System.out.println(String.format("本次[%d]结果:%s", i, sum));
        }
        System.out.println("-----------------");
    }

}

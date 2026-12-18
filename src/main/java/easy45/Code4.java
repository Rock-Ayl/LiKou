package easy45;

/**
 * 507. 完美数
 * 算术评级: 3
 * 同步题目状态
 * <p>
 * 简单
 * 相关标签
 * premium lock icon
 * 相关企业
 * 对于一个 正整数，如果它和除了它自身以外的所有 正因子 之和相等，我们称它为 「完美数」。
 * <p>
 * 给定一个 整数 n， 如果是完美数，返回 true；否则返回 false。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：num = 28
 * 输出：true
 * 解释：28 = 1 + 2 + 4 + 7 + 14
 * 1, 2, 4, 7, 和 14 是 28 的所有正因子。
 * 示例 2：
 * <p>
 * 输入：num = 7
 * 输出：false
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= num <= 108
 */
public class Code4 {

    public boolean checkPerfectNumber(int num) {
        //特殊
        if (num == 1) {
            //过
            return false;
        }
        //如果是奇数
        if (num % 2 != 0) {
            //过
            return false;
        }
        //和
        int sum = 1;
        //倍率
        int hit = 1;
        //索引
        int index = num / ++hit;
        //循环
        while (index > 1) {
            //如果是因子
            if (num % index == 0) {
                //叠加
                sum += index;
            }
            //如果不可能了
            if (sum > num) {
                //过
                return false;
            }
            //循环
            while (true) {
                //下一个
                int next = num / ++hit;
                //如果合法
                if (next * hit == num) {
                    //记录
                    index = next;
                    //跳出循环
                    break;
                }
            }
        }
        //返回结果
        return sum == num;
    }

    public static void main(String[] args) {
        System.out.println(new Code4().checkPerfectNumber(28));
    }

}

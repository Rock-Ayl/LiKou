package easy45;

/**
 * 4153. 最大可达等级
 * 同步题目状态
 * <p>
 * 简单
 * premium lock icon
 * 相关企业
 * 提示
 * 给你四个整数 x、fastRate、slowRate 和 t，其中 x 是当前等级，t 是可用总时间（分钟）。
 * <p>
 * 从任意等级 p 升到等级 p + 1 遵循以下规则：
 * <p>
 * 如果 p < 70，需要 fastRate 分钟。
 * 如果 p >= 70，需要 slowRate 分钟。
 * 只有经过 完整的所需时间 后，等级才会提升。
 * 等级不能超过 100。
 * 返回 t 分钟内能达到的 最大 等级。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入： x = 68, fastRate = 2, slowRate = 5, t = 9
 * <p>
 * 输出： 71
 * <p>
 * 解释：
 * <p>
 * 从等级 68 升到等级 70 需要 2 + 2 = 4 分钟。
 * 从等级 70 升到等级 71 又需要 5 分钟，总计 4 + 5 = 9 分钟。
 * 9 分钟已全部用完，因此无法再提升等级。
 * 所以，最大可达等级是 71。
 * 示例 2：
 * <p>
 * 输入： x = 70, fastRate = 2, slowRate = 5, t = 12
 * <p>
 * 输出： 72
 * <p>
 * 解释：
 * <p>
 * 从等级 70 升到等级 71 需要 5 分钟。
 * 从等级 71 升到等级 72 又需要 5 分钟，总计 5 + 5 = 10 分钟。
 * 剩余 2 分钟不足以达到等级 73。
 * 所以，最大可达等级是 72。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= x <= 100
 * 1 <= fastRate <= slowRate <= 100
 * 1 <= t <= 1000
 *
 */
public class Code9 {

    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        //循环
        while (t > 0) {
            //如果自高等级
            if (x == 100) {
                //跳出
                break;
            }
            //满足情况1
            if (x < 70 && t >= fastRate) {
                //升级
                x++;
                //消耗时间
                t -= fastRate;
            }
            //满足情况1
            else if (x >= 70 && t >= slowRate) {
                //升级
                x++;
                //消耗时间
                t -= slowRate;
            } else {
                //跳出
                break;
            }
        }
        //返回
        return x;
    }

    public static void main(String[] args) {
        System.out.println(new Code9().maxLevel(68, 2, 5, 9));
    }

}

package easy44;

import java.util.HashMap;
import java.util.Map;

/**
 * 914. 卡牌分组
 * 尝试过
 * 算术评级: 3
 * 第 104 场周赛
 * Q1
 * 同步题目状态
 * <p>
 * 1371
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定一副牌，每张牌上都写着一个整数。
 * <p>
 * 此时，你需要选定一个数字 X，使我们可以将整副牌按下述规则分成 1 组或更多组：
 * <p>
 * 每组都有 X 张牌。
 * 组内所有的牌上都写着相同的整数。
 * 仅当你可选的 X >= 2 时返回 true。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：deck = [1,2,3,4,4,3,2,1]
 * 输出：true
 * 解释：可行的分组是 [1,1]，[2,2]，[3,3]，[4,4]
 * 示例 2：
 * <p>
 * 输入：deck = [1,1,1,2,2,2,3,3]
 * 输出：false
 * 解释：没有满足要求的分组。
 * <p>
 * 提示：
 * <p>
 * 1 <= deck.length <= 104
 * 0 <= deck[i] < 104
 */
public class Code25 {

    public boolean hasGroupsSizeX(int[] deck) {
        //缓存
        Map<Integer, Integer> countMap = new HashMap<>();
        //循环
        for (int num : deck) {
            //记录存在
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        //最小数量
        int minCount = Integer.MAX_VALUE;
        //循环
        for (Integer count : countMap.values()) {
            //刷新最小
            minCount = Math.min(minCount, count);
        }
        //跳出标记
        out:
        //循环
        for (int thisCount = 2; thisCount <= minCount; thisCount++) {
            //循环
            for (Integer count : countMap.values()) {
                //如果不能整除
                if (count % thisCount != 0) {
                    //本轮过
                    continue out;
                }
            }
            //这个可以
            return true;
        }
        //默认不行
        return false;
    }

    public static void main(String[] args) {
        System.out.println(new Code25().hasGroupsSizeX(new int[]{1, 1, 1, 1, 2, 2, 2, 2, 2, 2}));
    }

}

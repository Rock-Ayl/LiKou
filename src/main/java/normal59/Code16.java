package normal59;

/**
 * LCP 29. 乐团站位
 * 尝试过
 * 同步题目状态
 * <p>
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 某乐团的演出场地可视作 num * num 的二维矩阵 grid（左上角坐标为 [0,0])，每个位置站有一位成员。乐团共有 9 种乐器，乐器编号为 1~9，每位成员持有 1 个乐器。
 * <p>
 * 为保证声乐混合效果，成员站位规则为：自 grid 左上角开始顺时针螺旋形向内循环以 1，2，...，9 循环重复排列。例如当 num = 5 时，站位如图所示
 * <p>
 * image.png
 * <p>
 * 请返回位于场地坐标 [Xpos,Ypos] 的成员所持乐器编号。
 * <p>
 * 示例 1：
 * <p>
 * 输入：num = 3, Xpos = 0, Ypos = 2
 * <p>
 * 输出：3
 * <p>
 * 解释：image.png
 * <p>
 * 示例 2：
 * <p>
 * 输入：num = 4, Xpos = 1, Ypos = 2
 * <p>
 * 输出：5
 * <p>
 * 解释：image.png
 * <p>
 * 提示：
 * <p>
 * 1 <= num <= 10^9
 * 0 <= Xpos, Ypos < num
 *
 */
public class Code16 {

    public int orchestraLayout(int num, int xPos, int yPos) {
        //要删除的[层级]
        int deleteDeep = Math.min(Math.min(xPos, yPos), Math.min(num - 1 - xPos, num - 1 - yPos));
        //要删除的[层级]的节点数
        long deleteDeepSum = deleteDeepSum(num, deleteDeep);
        //最终,我们的目标[层级],开始的节点编号
        long firstNum = deleteDeepSum % 9 + 1;
        //目标层级的节点数量
        long sum = length(num - deleteDeep * 2);
        //目标节点与起始节点的距离
        long way = (xPos + yPos) - (deleteDeep + deleteDeep);
        //目标节点索引
        long index;
        //两种情况,正反
        if (xPos <= yPos) {
            //第几个索引
            index = way;
        } else {
            //第几个索引
            index = sum - way;
        }
        //返回目标结果
        return (int) ((firstNum + index - 1) % 9 + 1);
    }

    //计算这个层级,一共多少个节点
    private long deleteDeepSum(int num, int deleteDeep) {
        //根据[公式]计算本次所有层级节点
        long result = 4L * deleteDeep * (num - deleteDeep);
        //返回
        return result;
    }

    //一层有多少个节点[公式],仅用来展示
    private long length(int num) {
        //实现
        return num * 4L - 4;
    }

    public static void main(String[] args) {
        System.out.println(new Code16().orchestraLayout(4, 1, 2));
    }

}

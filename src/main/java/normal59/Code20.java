package normal59;

/**
 * 4130. 获得糖果需要的时间
 * 同步题目状态
 * <p>
 * 中等
 * premium lock icon
 * 相关企业
 * 提示
 * 给你两个整数 numAdults 和 numChildren。
 * <p>
 * 一家糖果店有两个队列。成人队列里有 numAdults 个成人，而儿童队列里有 numChildren 个儿童，后面还跟着一个名叫 Bob 的孩子，总共有 numChildren + 1 个儿童。
 * <p>
 * 每过 5 分钟（从时间 0 开始），糖果店会打开一袋装有 12 颗糖果的袋子，并立即将它们分发给队列最前面的人，每人分得一颗糖。每个人在收到糖果后会离开队列。
 * <p>
 * 每袋糖果的分配规则如下：
 * <p>
 * 8 颗糖果分给儿童队列，4 颗糖果分给成人队列。
 * 如果任一队列的人数少于其分配的份额，多余的糖果将分配给另一个队列。
 * 每个人在领到一颗糖果后离开队列。两条队列都为空后剩下的糖果则不再使用。
 * <p>
 * 返回 Bob 收到糖果的时间（以分钟为单位）。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入：numAdults = 9, numChildren = 15
 * <p>
 * 输出：5
 * <p>
 * 解释：
 * <p>
 * 在 time = 0 时，第一袋糖果分发给了 4 个成人和 8 个儿童。
 * 分发后，成人队列中还剩 5 个成人，儿童队列中在 Bob 之前还剩 7 个儿童，这使得他成为儿童队列中的第 8 个儿童。
 * 在 time = 5 时，第二袋糖果被打开，Bob 收到了一颗糖果。因此，答案是 5。
 * 示例 2:
 * <p>
 * 输入：numAdults = 6, numChildren = 16
 * <p>
 * 输出：5
 * <p>
 * 解释：
 * <p>
 * 在 time = 0 时，第一袋糖果分发给了 4 个成人和 8 个儿童。
 * 分发后，成人队列中还剩 2 个成人，儿童队列中在 Bob 之前还剩 8 个儿童，这使得他成为儿童队列中的第 9 个儿童。
 * 在 time = 5 时，第二袋糖果被打开。剩余的 2 个成人收到了糖果，留下 10 颗糖果分给儿童队列。因为 Bob 是队列中的第 9 个儿童，所以他收到了一颗糖果。因此，答案是 5。
 * 示例 3：
 * <p>
 * 输入：numAdults = 7, numChildren = 3
 * <p>
 * 输出：0
 * <p>
 * 解释：
 * <p>
 * 在 time = 0 时，第一袋糖果被打开。共有 7 个成人和 4 个儿童（包括 Bob），总共 11 个人。
 * 儿童队列用掉了8颗糖果中的4颗。剩余未使用的4颗糖果转给成人队列，使成人队列共有8颗糖果，足够分给全部7位成人。
 * 每个人都领到了一颗糖果，包括Bob。因此，答案是0。
 * <p>
 * <p>
 * 提示:
 * <p>
 * 0 <= numAdults, numChildren <= 100
 */
public class Code20 {

    //大人一次分4
    private int adult = 4;
    //小孩一次分8
    private int child = 8;
    //每次分发的时间
    private int changeTime = 5;

    public int candyDistribution(int numAdults, int numChildren) {
        //完整分的次数
        int count = Math.min(numAdults / adult, numChildren / child);
        //计算完整分
        numAdults -= count * adult;
        numChildren -= count * child;
        //如果剩余的小孩人数不足一次的,说明小孩队列先分完
        if (numChildren < child) {
            //直接返回结果
            return count * changeTime;
        }
        //大人、小孩合并
        int nums = numAdults + numChildren;
        //每次分发合并
        int add = adult + child;
        //计算分发次数
        int count2 = nums / add;
        //返回
        return count * changeTime + count2 * changeTime;
    }

    public static void main(String[] args) {
        System.out.println(new Code20().candyDistribution(9, 15));
    }

}

package normal60;

import java.util.Arrays;

/**
 * 646. 最长数对链
 * 尝试过
 * 算术评级: 5
 * 同步题目状态
 * <p>
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给你一个由 n 个数对组成的数对数组 pairs ，其中 pairs[i] = [lefti, righti] 且 lefti < righti 。
 * <p>
 * 现在，我们定义一种 跟随 关系，当且仅当 b < c 时，数对 p2 = [c, d] 才可以跟在 p1 = [a, b] 后面。我们用这种形式来构造 数对链 。
 * <p>
 * 找出并返回能够形成的 最长数对链的长度 。
 * <p>
 * 你不需要用到所有的数对，你可以以任何顺序选择其中的一些数对来构造。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：pairs = [[1,2], [2,3], [3,4]]
 * 输出：2
 * 解释：最长的数对链是 [1,2] -> [3,4] 。
 * 示例 2：
 * <p>
 * 输入：pairs = [[1,2],[7,8],[4,5]]
 * 输出：3
 * 解释：最长的数对链是 [1,2] -> [4,5] -> [7,8] 。
 * <p>
 * <p>
 * 提示：
 * <p>
 * n == pairs.length
 * 1 <= n <= 1000
 * -1000 <= lefti < righti <= 1000
 */
public class Code4 {

    private static class Node {

        //左右
        private int left;
        private int right;
        //最大链接
        private int maxLink = 1;

        //初始化
        public Node(int left, int right) {
            this.left = left;
            this.right = right;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "left=" + left +
                    ", right=" + right +
                    ", maxLink=" + maxLink +
                    '}';
        }

    }

    public int findLongestChain(int[][] pairs) {
        //节点数组
        Node[] leftNodeArr = new Node[pairs.length];
        Node[] rightNodeArr = new Node[pairs.length];
        //循环
        for (int i = 0; i < pairs.length; i++) {
            //初始化节点
            Node node = new Node(pairs[i][0], pairs[i][1]);
            //构建节点
            leftNodeArr[i] = node;
            rightNodeArr[i] = node;
        }
        //排序
        Arrays.sort(leftNodeArr, (a, b) -> a.left - b.left);
        Arrays.sort(rightNodeArr, (a, b) -> a.right - b.right);
        //最大情况
        int max = 1;
        //索引
        int index = 0;
        //循环
        for (int i = 0; i < rightNodeArr.length; i++) {
            //当前左边节点
            Node leftNode = rightNodeArr[i];
            //如果没办法作为右边了
            while (index < leftNodeArr.length && leftNodeArr[index].left <= leftNode.right) {
                //+1
                index++;
            }
            //循环
            for (int j = index; j < leftNodeArr.length; j++) {
                //当前右边节点
                Node rightNode = leftNodeArr[j];
                //刷新最大节点
                rightNode.maxLink = Math.max(rightNode.maxLink, leftNode.maxLink + 1);
                //刷新最大结果
                max = Math.max(max, rightNode.maxLink);
            }
        }
        //返回
        return max;
    }

    public static void main(String[] args) {
        //System.out.println(new Code4().findLongestChain(new int[][]{{1, 2}, {7, 8}, {4, 5}}));;
        //new Code4().findLongestChain(new int[][]{{1, 2}, {1, 4}, {2, 3}});
        System.out.println(new Code4().findLongestChain(new int[][]{
                {9, 10},
                {9, 10},
                {4, 5},
                {-9, -3},
                {-9, 1},
                {0, 3},
                {6, 10},
                {-5, -4},
                {-7, -6}
        }));
    }

}
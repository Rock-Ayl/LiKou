package normal59;

import java.util.HashSet;
import java.util.Set;

/**
 * LCR 118. 冗余连接
 * 尝试过
 * 同步题目状态
 * <p>
 * 中等
 * 相关标签
 * premium lock icon
 * 相关企业
 * 树可以看成是一个连通且 无环 的 无向 图。
 * <p>
 * 给定往一棵 n 个节点 (节点值 1～n) 的树中添加一条边后的图。添加的边的两个顶点包含在 1 到 n 中间，且这条附加的边不属于树中已存在的边。图的信息记录于长度为 n 的二维数组 edges ，edges[i] = [ai, bi] 表示图中在 ai 和 bi 之间存在一条边。
 * <p>
 * 请找出一条可以删去的边，删除后可使得剩余部分是一个有着 n 个节点的树。如果有多个答案，则返回数组 edges 中最后出现的边。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * <p>
 * <p>
 * 输入: edges = [[1,2],[1,3],[2,3]]
 * 输出: [2,3]
 * 示例 2：
 * <p>
 * <p>
 * <p>
 * 输入: edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
 * 输出: [1,4]
 * <p>
 * <p>
 * 提示:
 * <p>
 * n == edges.length
 * 3 <= n <= 1000
 * edges[i].length == 2
 * 1 <= ai < bi <= edges.length
 * ai != bi
 * edges 中无重复元素
 * 给定的图是连通的
 * <p>
 * <p>
 * 注意：本题与主站 684 题相同：  https://leetcode.cn/problems/redundant-connection/
 */
public class Code14 {

    private static class Node {

        //节点值
        private int val;

        //下一个节点
        private Set<Node> nextSet = new HashSet<>();

        //初始化
        public Node(int val) {
            this.val = val;
        }

        //方便调试
        @Override
        public String toString() {
            return "Node{" +
                    "val=" + val +
                    ", nextSet=" + nextSet.size() +
                    '}';
        }

    }

    public int[] findRedundantConnection(int[][] edges) {
        //节点
        Node[] nodeArr = new Node[edges.length + 1];
        //循环
        for (int i = 1; i <= edges.length; i++) {
            //初始化
            nodeArr[i] = new Node(i);
        }
        //循环
        for (int i = 0; i < edges.length; i++) {
            //关联
            nodeArr[edges[i][0]].nextSet.add(nodeArr[edges[i][1]]);
            nodeArr[edges[i][1]].nextSet.add(nodeArr[edges[i][0]]);
        }
        //逊汗
        for (int i = 1; i < nodeArr.length; i++) {
            //尝试删除无法删除的节点
            tryRemove(nodeArr[i]);
        }
        //倒序
        for (int i = edges.length - 1; i >= 0; i--) {
            //获取两个节点
            Node node1 = nodeArr[edges[i][0]];
            Node node2 = nodeArr[edges[i][1]];
            //如果都可以删除
            if (node2.nextSet.size() > 1 && node1.nextSet.contains(node2)) {
                //返回
                return edges[i];
            }
        }
        //默认空
        return null;
    }

    //尝试删除无法删除的节点
    private void tryRemove(Node node) {
        //如果至少还有2个,那么它无事
        if (node.nextSet.size() > 1) {
            //过
            return;
        }
        //如果没有
        if (node.nextSet.isEmpty()) {
            //也过
            return;
        }
        //获取另一个节点
        Node otherNode = node.nextSet.stream().findFirst().get();
        //删除二者关联
        otherNode.nextSet.remove(node);
        node.nextSet.remove(otherNode);
        //递归
        tryRemove(otherNode);
    }

    public static void main(String[] args) {
        Code14 code14 = new Code14();
        int[][] edges = {{9, 10}, {5, 8}, {2, 6}, {1, 5}, {3, 8}, {4, 9}, {8, 10}, {4, 10}, {6, 8}, {7, 9}};
        int[] res = code14.findRedundantConnection(edges);
        System.out.println(res);
    }
}

package difficult5;

import java.util.HashSet;
import java.util.Set;

/**
 * 1761. 一个图中连通三元组的最小度数
 * 算术评级: 6
 * 第 228 场周赛
 * Q4
 * 同步题目状态
 * <p>
 * 2005
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个无向图，整数 n 表示图中节点的数目，edges 数组表示图中的边，其中 edges[i] = [ui, vi] ，表示 ui 和 vi 之间有一条无向边。
 * <p>
 * 一个 连通三元组 指的是 三个 节点组成的集合且这三个点之间 两两 有边。
 * <p>
 * 连通三元组的度数 是所有满足此条件的边的数目：一个顶点在这个三元组内，而另一个顶点不在这个三元组内。
 * <p>
 * 请你返回所有连通三元组中度数的 最小值 ，如果图中没有连通三元组，那么返回 -1 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * <p>
 * 输入：n = 6, edges = [[1,2],[1,3],[3,2],[4,1],[5,2],[3,6]]
 * 输出：3
 * 解释：只有一个三元组 [1,2,3] 。构成度数的边在上图中已被加粗。
 * 示例 2：
 * <p>
 * <p>
 * 输入：n = 7, edges = [[1,3],[4,1],[4,3],[2,5],[5,6],[6,7],[7,5],[2,6]]
 * 输出：0
 * 解释：有 3 个三元组：
 * 1) [1,4,3]，度数为 0 。
 * 2) [2,5,6]，度数为 2 。
 * 3) [5,6,7]，度数为 2 。
 * <p>
 * <p>
 * 提示：
 * <p>
 * 2 <= n <= 400
 * edges[i].length == 2
 * 1 <= edges.length <= n * (n-1) / 2
 * 1 <= ui, vi <= n
 * ui != vi
 * 图中没有重复的边。
 */
public class Code9 {

    private static class Node {

        //节点编号
        private int num;

        //关联节点
        private Set<Node> nextSet = new HashSet<>();

        //初始化
        public Node(int num) {
            this.num = num;
        }

        @Override
        public String toString() {
            return String.format("Node{num=%d, nextSet=%s}", num, nextSet.size());
        }

    }

    public int minTrioDegree(int n, int[][] edges) {
        //节点数组
        Node[] nodeArr = new Node[n + 1];
        //循环
        for (int i = 1; i <= n; i++) {
            //初始化
            nodeArr[i] = new Node(i);
        }
        //循环
        for (int[] edge : edges) {
            //添加关联节点
            nodeArr[edge[0]].nextSet.add(nodeArr[edge[1]]);
            nodeArr[edge[1]].nextSet.add(nodeArr[edge[0]]);
        }
        //结果
        int result = Integer.MAX_VALUE;
        //循环
        for (int i = 1; i < nodeArr.length; i++) {
            //计算,刷新本次最小值
            result = Math.min(count(nodeArr[i]), result);
        }
        //返回
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    //计算三元组、返回度数
    private int count(Node firstNode) {
        //结果
        int result = Integer.MAX_VALUE;
        //循环2
        for (Node secondNode : firstNode.nextSet) {
            //如果不是预期顺序
            if (secondNode.num < firstNode.num) {
                //本轮过
                continue;
            }
            //循环3
            for (Node thirdNode : secondNode.nextSet) {
                //如果是一个
                if (thirdNode == firstNode) {
                    //本轮过
                    continue;
                }
                //如果不是预期顺序
                if (thirdNode.num < secondNode.num) {
                    //本轮过
                    continue;
                }
                //如果是目标三元组
                if (thirdNode.nextSet.contains(firstNode)) {
                    //计算,刷新本次最小值
                    result = Math.min(firstNode.nextSet.size() + secondNode.nextSet.size() + thirdNode.nextSet.size() - 6, result);
                }
            }
        }
        //返回
        return result;
    }

    public static void main(String[] args) {

        /*System.out.println(new Code9().minTrioDegree(6, new int[][]{
                {1, 2}, {1, 3}, {3, 2}, {4, 1}, {5, 2}, {3, 6}
        }));

         */

        System.out.println(new Code9().minTrioDegree(6, new int[][]{
                {6, 5}, {4, 3}, {5, 1}, {1, 4}, {2, 3}, {4, 5}, {2, 6}, {1, 3}
        }));

    }

}

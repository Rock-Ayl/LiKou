package normal59;

import java.util.HashSet;
import java.util.Set;

/**
 * 886. 可能的二分法
 * 尝试过
 * 算术评级: 5
 * 第 97 场周赛
 * Q3
 * 同步题目状态
 * <p>
 * 1795
 * 相关标签
 * premium lock icon
 * 相关企业
 * 给定一组 n 人（编号为 1, 2, ..., n）， 我们想把每个人分进任意大小的两组。每个人都可能不喜欢其他人，那么他们不应该属于同一组。
 * <p>
 * 给定整数 n 和数组 dislikes ，其中 dislikes[i] = [ai, bi] ，表示不允许将编号为 ai 和  bi的人归入同一组。当可以用这种方法将所有人分进两组时，返回 true；否则返回 false。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：n = 4, dislikes = [[1,2],[1,3],[2,4]]
 * 输出：true
 * 解释：group1 [1,4], group2 [2,3]
 * 示例 2：
 * <p>
 * 输入：n = 3, dislikes = [[1,2],[1,3],[2,3]]
 * 输出：false
 * 示例 3：
 * <p>
 * 输入：n = 5, dislikes = [[1,2],[2,3],[3,4],[4,5],[1,5]]
 * 输出：false
 * <p>
 * <p>
 * 提示：
 * <p>
 * 1 <= n <= 2000
 * 0 <= dislikes.length <= 104
 * dislikes[i].length == 2
 * 1 <= dislikes[i][j] <= n
 * ai < bi
 * dislikes 中每一组都 不同
 *
 */
public class Code22 {

    private static class Node {

        //数字
        private int num;

        //分组
        private int group = -1;

        //必定其他分组的节点
        private Set<Node> otherGroupSet = new HashSet<>();

        //初始化
        public Node(int num) {
            this.num = num;
        }

        @Override
        public String toString() {
            return "Node{" +
                    "num=" + num +
                    ", group=" + group +
                    ", otherGroupSet=" + otherGroupSet.size() +
                    '}';
        }

    }

    public boolean possibleBipartition(int n, int[][] dislikes) {
        //节点数组
        Node[] nodeArr = new Node[n + 1];
        //循环
        for (int i = 1; i <= n; i++) {
            //初始化
            nodeArr[i] = new Node(i);
        }
        //循环
        for (int[] dislike : dislikes) {
            //记录关系
            nodeArr[dislike[0]].otherGroupSet.add(nodeArr[dislike[1]]);
            nodeArr[dislike[1]].otherGroupSet.add(nodeArr[dislike[0]]);
        }
        //循环
        for (int i = 1; i < nodeArr.length; i++) {
            //递归分组实现
            boolean next = addGroup(nodeArr[i], 1, false);
            //如果失败了
            if (next == false) {
                //失败
                return false;
            }
        }
        //默认成功
        return true;
    }

    //递归分组实现
    private boolean addGroup(Node node, int group, boolean must) {
        //如果已经分配
        if (node.group == group) {
            //成功
            return true;
        }
        //如果未分组
        else if (node.group == -1) {
            //分组
            node.group = group;
            //下一个分组
            int nextGroup = group == 1 ? 2 : 1;
            //递归分组
            for (Node otherNode : node.otherGroupSet) {
                //递归
                boolean next = addGroup(otherNode, nextGroup, true);
                //如果失败
                if (next == false) {
                    //直接返回
                    return false;
                }
            }
        } else {
            //如果必须分组
            if (must) {
                //失败
                return false;
            }
        }
        //成功
        return true;
    }

    public static void main(String[] args) {

        System.out.println(new Code22().possibleBipartition(4, new int[][]{
                {1, 2},
                {1, 3},
                {2, 4}
        }));

        /*
        System.out.println(new Code22().possibleBipartition(5, new int[][]{
                {1, 2},
                {3, 4},
                {4, 5},
                {3, 5}
        }));
         */

    }

}

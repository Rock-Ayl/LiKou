package normal60;

import java.util.*;

/**
 * 2039. 网络空闲的时刻
 * 算术评级: 6
 * 第 63 场双周赛
 * Q3
 * 同步题目状态
 * <p>
 * 1865
 * 相关标签
 * premium lock icon
 * 相关企业
 * 提示
 * 给你一个有 n 个服务器的计算机网络，服务器编号为 0 到 n - 1 。同时给你一个二维整数数组 edges ，其中 edges[i] = [ui, vi] 表示服务器 ui 和 vi 之间有一条信息线路，在 一秒 内它们之间可以传输 任意 数目的信息。再给你一个长度为 n 且下标从 0 开始的整数数组 patience 。
 * <p>
 * 题目保证所有服务器都是 相通 的，也就是说一个信息从任意服务器出发，都可以通过这些信息线路直接或间接地到达任何其他服务器。
 * <p>
 * 编号为 0 的服务器是 主 服务器，其他服务器为 数据 服务器。每个数据服务器都要向主服务器发送信息，并等待回复。信息在服务器之间按 最优 线路传输，也就是说每个信息都会以 最少时间 到达主服务器。主服务器会处理 所有 新到达的信息并 立即 按照每条信息来时的路线 反方向 发送回复信息。
 * <p>
 * 在 0 秒的开始，所有数据服务器都会发送各自需要处理的信息。从第 1 秒开始，每 一秒最 开始 时，每个数据服务器都会检查它是否收到了主服务器的回复信息（包括新发出信息的回复信息）：
 * <p>
 * 如果还没收到任何回复信息，那么该服务器会周期性 重发 信息。数据服务器 i 每 patience[i] 秒都会重发一条信息，也就是说，数据服务器 i 在上一次发送信息给主服务器后的 patience[i] 秒 后 会重发一条信息给主服务器。
 * 否则，该数据服务器 不会重发 信息。
 * 当没有任何信息在线路上传输或者到达某服务器时，该计算机网络变为 空闲 状态。
 * <p>
 * 请返回计算机网络变为 空闲 状态的 最早秒数 。
 * <p>
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * example 1
 * <p>
 * 输入：edges = [[0,1],[1,2]], patience = [0,2,1]
 * 输出：8
 * 解释：
 * 0 秒最开始时，
 * - 数据服务器 1 给主服务器发出信息（用 1A 表示）。
 * - 数据服务器 2 给主服务器发出信息（用 2A 表示）。
 * <p>
 * 1 秒时，
 * - 信息 1A 到达主服务器，主服务器立刻处理信息 1A 并发出 1A 的回复信息。
 * - 数据服务器 1 还没收到任何回复。距离上次发出信息过去了 1 秒（1 < patience[1] = 2），所以不会重发信息。
 * - 数据服务器 2 还没收到任何回复。距离上次发出信息过去了 1 秒（1 == patience[2] = 1），所以它重发一条信息（用 2B 表示）。
 * <p>
 * 2 秒时，
 * - 回复信息 1A 到达服务器 1 ，服务器 1 不会再重发信息。
 * - 信息 2A 到达主服务器，主服务器立刻处理信息 2A 并发出 2A 的回复信息。
 * - 服务器 2 重发一条信息（用 2C 表示）。
 * ...
 * 4 秒时，
 * - 回复信息 2A 到达服务器 2 ，服务器 2 不会再重发信息。
 * ...
 * 7 秒时，回复信息 2D 到达服务器 2 。
 * <p>
 * 从第 8 秒开始，不再有任何信息在服务器之间传输，也不再有信息到达服务器。
 * 所以第 8 秒是网络变空闲的最早时刻。
 * 示例 2：
 * <p>
 * example 2
 * <p>
 * 输入：edges = [[0,1],[0,2],[1,2]], patience = [0,10,10]
 * 输出：3
 * 解释：数据服务器 1 和 2 第 2 秒初收到回复信息。
 * 从第 3 秒开始，网络变空闲。
 * <p>
 * <p>
 * 提示：
 * <p>
 * n == patience.length
 * 2 <= n <= 105
 * patience[0] == 0
 * 对于 1 <= i < n ，满足 1 <= patience[i] <= 105
 * 1 <= edges.length <= min(105, n * (n - 1) / 2)
 * edges[i].length == 2
 * 0 <= ui, vi < n
 * ui != vi
 * 不会有重边。
 * 每个服务器都直接或间接与别的服务器相连。
 */
public class Code1 {

    private static class Node {

        //节点id
        private int id;

        //距离主节点的路径时间
        private int time = -1;

        //节点耐心值
        private int patience;

        //下一级路线节点
        private List<Node> nextNodeList = new ArrayList<>();

        //初始化
        public Node(int id, int patience) {
            this.id = id;
            this.patience = patience;
        }

        //方便调试
        @Override
        public String toString() {
            return String.format("Node{id=%d,time=%d,patience=%d,nextNodeList=%s}",
                    id,
                    time,
                    patience,
                    nextNodeList.size()
            );
        }

    }

    public int networkBecomesIdle(int[][] edges, int[] patience) {
        //节点数量
        int n = patience.length;
        //节点数组
        Node[] nodeArr = new Node[n];
        //循环
        for (int i = 0; i < n; i++) {
            //初始化
            nodeArr[i] = new Node(i, patience[i]);
        }
        //循环
        for (int[] edge : edges) {
            //添加下一级路线节点
            nodeArr[edge[0]].nextNodeList.add(nodeArr[edge[1]]);
            nodeArr[edge[1]].nextNodeList.add(nodeArr[edge[0]]);
        }
        //主服务器,递归记录每个节点到主节点的时间
        buildTime(nodeArr[0]);
        //最大结果
        int max = 0;
        //循环每个节点
        for (Node node : nodeArr) {
            //刷新最大空闲时间
            max = Math.max(max, countMax(node));
        }
        //返回
        return max;
    }

    //计算单一节点结果
    private int countMax(Node node) {
        //root不处理
        if (node.time <= 0) {
            //过
            return 0;
        }
        //一轮的时间
        int onceTime = 2 * node.time;
        //最后一次重发时间
        int lastSendTime = (onceTime - 1) / node.patience * node.patience;
        //返回
        return lastSendTime + onceTime + 1;
    }

    //递归记录每个节点到主节点的时间
    private void buildTime(Node root) {
        //初始化主节点时间
        root.time = 0;
        //初始化第一轮
        List<Node> nodeList = Arrays.asList(root);
        //如果还有
        while (nodeList.isEmpty() == false) {
            //下一轮列表
            List<Node> nextNodeList = new ArrayList<>();
            //循环
            for (Node node : nodeList) {
                //循环2
                for (Node nextNode : node.nextNodeList) {
                    //如果未处理
                    if (nextNode.time == -1) {
                        //更新时间
                        nextNode.time = node.time + 1;
                        //加入列表
                        nextNodeList.add(nextNode);
                    }
                }
            }
            //更新下一轮列表
            nodeList = nextNodeList;
        }
    }

    public static void main(String[] args) {
        System.out.println(new Code1().networkBecomesIdle(new int[][]{
                {0, 1},
                {1, 2}
        }, new int[]{0, 2, 1}));
    }

}

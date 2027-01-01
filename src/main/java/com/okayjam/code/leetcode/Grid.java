package com.okayjam.code.leetcode;

import java.util.*;

/**
 * @author Chen weiguang chen2621978@gmail.com
 * &#064;date  2022/08/02 20:05
 **/
public class Grid {
    public static void main(String[] args) {
        System.out.println("Default main method!");
        new Grid().validTicTacToe(new String[]{"XOX", "O O", "XOX"});
    }

    private final static int[][] DIRECTIONS4 = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
    private final int[][] direction = new int[][] {{-1,-1},{-1,0},{-1,1}, {0,-1},{0,1}, {1,-1},{1,0},{1,1}};

    // 标准并查集实现（带路径压缩）
    private static class UnionFind {
        private final int[] parent;

        public UnionFind(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // 路径压缩
            }
            return parent[x];
        }
        public void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                parent[rootX] = rootY;
            }
        }
    }

    /**
     * 836. 矩形重叠
     * @param rec1 rec1
     * @param rec2 rec2
     * @return ans
     */
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        if (rec1[1] >= rec2[3] || rec1[3] <= rec2[1]) return false;
        if (rec1[0] >= rec2[2] || rec1[2] <= rec2[0]) return false;
        return true;
    }

    /**
     * 835. 图像重叠
     * @param img1 img1
     * @param img2 img2
     * @return ans
     */
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n = img1.length;
        List<int[]> ones1 = new ArrayList<>();
        List<int[]> ones2 = new ArrayList<>();

        // 1. 收集所有 1 的坐标（矩阵每个位置只扫一次，坐标唯一不重复）
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (img1[r][c] == 1) {
                    ones1.add(new int[]{r, c});
                }
                if (img2[r][c] == 1) {
                    ones2.add(new int[]{r, c});
                }
            }
        }
        // 2. 位移范围是 [-(n - 1), n - 1]，加 offset 映射到 [0, 2n - 2]，防止数组下标为负
        int offset = n - 1;
        int size = 2 * n - 1;
        int[][] cnt = new int[size][size];
        int ans = 0;
        // 3. 按位移向量 (dx, dy) 分桶计数（统一用 img2 - img1）
        for (int[] p1 : ones1) {
            for (int[] p2 : ones2) {
                int dx = p2[0] - p1[0] + offset;
                int dy = p2[1] - p1[1] + offset;
                // 同一个位移下 p1 和 p2 一一对应，不会重复计数
                cnt[dx][dy]++;
                // ans 只记录所有桶里的最大值，不累加不同位移的结果
                if (cnt[dx][dy] > ans) {
                    ans = cnt[dx][dy];
                }
            }
        }
        return ans;
    }

    /**
     * 832. 翻转图像
     * @param image image
     * @return ans
     */
    public int[][] flipAndInvertImage(int[][] image) {
        int m = image.length, n = image[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0, k = n - 1; j < k; j++, k--) {
                // 如果前后不一样，交换后反转没有变化，所以不需要操作，如果一样，那就反转就行
                if (image[i][j] == image[i][k]) image[i][k] = (image[i][j] ^= 1);
            }
            // 中间一位没有交换，需要反转
            if ((n & 1) == 1) image[i][n / 2] ^= 1;
        }
        return image;
    }

    /**
     * 807. 保持城市天际线
     * 贪心：每个位置能增高的上限，取决于所在行最大值（东西天际线）与所在列最大值（南北天际线）的较小值。
     * 时间复杂度：O(n^2)，空间复杂度：O(n)
     * @param grid grid
     * @return ans
     */
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int n = grid.length;
        // 每行的最大值（东西方向天际线）
        int[] wMax = new int[n];
        // 每列的最大值（南北方向天际线）
        int[] hMax = new int[n];
        // 1. 预处理统计各行、各列的最高建筑
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                wMax[i] = Math.max(wMax[i], grid[i][j]);
                hMax[j] = Math.max(hMax[j], grid[i][j]);
            }
        }
        // 2. 贪心累加：在不突破行列天际线的前提下，将每座建筑升至最高允许高度
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ans += Math.min(wMax[i], hMax[j]) - grid[i][j];
            }
        }
        return ans;
    }

    /**
     * 802. 找到最终的安全状态
     * 在规定的数据量中，三色标记 DFS 更快
     * 如果节点规模达到 10^5 - 106 且图退化成一条单向长链，递归 DFS 会直接抛出 StackOverflowError,使用方法2 基于堆内存队列的 BFS
     * @param graph graph
     * @return ans
     */
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        // 0: 未访问
        // 1: 正在当前递归栈中访问（或已确认为会入环的危险节点）
        // 2: 已确认所有出边均通向安全节点（安全节点）
        int[] color = new int[n];
        List<Integer> ans = new ArrayList<>();

        // 按升序遍历每个节点，符合安全条件的直接加入结果集，天然有序
        for (int i = 0; i < n; i++) {
            if (eventualSafeNodesDfs(i, graph, color)) {
                ans.add(i);
            }
        }
        return ans;
    }

    private boolean eventualSafeNodesDfs(int u, int[][] graph, int[] color) {
        // 记忆化剪枝：如果节点已被访问过，直接返回其是否安全（只有状态 2 为安全）
        if (color[u] > 0) {
            return color[u] == 2;
        }
        // 先假设当前节点在访问中（危险状态）
        color[u] = 1;
        for (int v : graph[u]) {
            // 只要有一条出边通向环（或已知的危险节点），当前节点 u 就不安全
            // 注意：此处直接 return false，刻意保留 color[u] = 1 作为“危险”缓存
            if (!eventualSafeNodesDfs(v, graph, color)) {
                return false;
            }
        }
        // 所有出边均已安全返回，正式将 u 标记为安全节点
        color[u] = 2;
        return true;
    }


    public List<Integer> eventualSafeNodes2(int[][] graph) {
        int n = graph.length;
        // 反图：revGraph.get(v) 存储所有指向 v 的前驱节点 u
        List<List<Integer>> revGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            revGraph.add(new ArrayList<>());
        }
        // 记录原图中每个节点的出度
        int[] outDegree = new int[n];
        for (int u = 0; u < n; u++) {
            outDegree[u] = graph[u].length;
            for (int v : graph[u]) {
                // 原图有边 u -> v，反图记录 v -> u
                revGraph.get(v).add(u);
            }
        }
        // 将所有初始出度为 0 的终端节点入队，作为第一批安全节点
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (outDegree[i] == 0) {
                queue.offer(i);
            }
        }
        // BFS 逐层剥离：安全节点的前驱节点减去一条“安全出边”
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int prev : revGraph.get(curr)) {
                // 当 prev 的所有出边都通向安全节点时，prev 也成为安全节点
                if (--outDegree[prev] == 0) {
                    queue.offer(prev);
                }
            }
        }

        // 按升序收集所有出度被成功消为 0 的节点
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (outDegree[i] == 0) {
                ans.add(i);
            }
        }
        return ans;
    }


    /**
     * 797. 所有可能的路径
     * @param graph graph
     * @return ans
     */
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        allPathsSourceTargetDfs(graph, 0, path, ans);
        return ans;
    }

    private void allPathsSourceTargetDfs(int[][] graph, int u, List<Integer> path, List<List<Integer>> ans) {
        if (u == graph.length - 1) {
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int next : graph[u]) {
            path.add(next);
            allPathsSourceTargetDfs(graph, next, path, ans);
            path.remove(path.size() - 1);
        }
    }

    /**
     * 794. 有效的井字游戏
     * 正负抵消计数法：
     * 将 'X' 记为 +1，'O' 记为 -1，空格记为 0。
     * 一次遍历同时统计：全局棋子数量差（turns）以及 8 条连线（3行 + 3列 + 2对角线）的累计和。
     * @param board board
     * @return ans
     */
    public boolean validTicTacToe(String[] board) {
        // turns = X的数量 - O的数量；diag 为主对角线累计和，antiDiag 为副对角线累计和
        int turns = 0, diag = 0, antiDiag = 0;
        // rows[i] 记录第 i 行的累计和，cols[j] 记录第 j 列的累计和
        int[] rows = new int[3], cols = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                char c = board[i].charAt(j);
                // 映射当前格子分值：X -> +1, O -> -1, 空格 -> 0
                int val = c == 'X' ? 1 : (c == 'O' ? -1 : 0);

                turns += val;
                rows[i] += val;
                cols[j] += val;
                // 主对角线：(0,0), (1,1), (2,2)
                if (i == j) diag += val;
                // 副对角线：(0,2), (1,1), (2,0) —— 注意中心格 (1,1) 会同时命中两个 if
                if (i + j == 2) antiDiag += val;
            }
        }

        // 只有整条线全为 'X' 时累计和才为 3（混入 'O' 或空格都会导致和小于 3）
        boolean xWin = rows[0] == 3 || rows[1] == 3 || rows[2] == 3
                || cols[0] == 3 || cols[1] == 3 || cols[2] == 3
                || diag == 3 || antiDiag == 3;
        // 同理，只有整条线全为 'O' 时累计和才为 -3
        boolean oWin = rows[0] == -3 || rows[1] == -3 || rows[2] == -3
                || cols[0] == -3 || cols[1] == -3 || cols[2] == -3
                || diag == -3 || antiDiag == -3;

        // 边界 1：X 先手交替落子，任意合法局面 X 只能比 O 多 1 个（turns == 1）或一样多（turns == 0）
        if (turns != 0 && turns != 1) return false;
        // 边界 2：若 X 获胜，最后一步必为 X 所下，此时 X 必须比 O 多 1 个
        if (xWin && turns != 1) return false;
        // 边界 3：若 O 获胜，最后一步必为 O 所下，此时 X 和 O 数量必须相等
        // （注：若 xWin 与 oWin 同时为 true，turns 不可能同时满足 == 1 和 == 0，会自动在此处拦截）
        if (oWin && turns != 0) return false;

        // 其余情况（包含无人获胜的未下满棋盘与平局满盘）均合法
        return true;
    }

    /**
     * 789. 逃脱阻碍者
     * 1. 必要性：只要有阻碍者满足先到target必输，因为它有一个必胜的“守株待兔”策略
     * 2. 充分性：若所有阻碍者满足 d(S, T) < d(G_i, T)，玩家必赢玩家同样只需采取最简单的策略：沿任意一条最短路径全速直奔终点
     * @param ghosts g
     * @param target t
     * @return ans
     */
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        // 玩家从 (0, 0) 到 target 的曼哈顿距离
        int playerDist = manhattanDistance(0, 0, target[0], target[1]);

        for (int[] ghost : ghosts) {
            int ghostDist = manhattanDistance(ghost[0], ghost[1], target[0], target[1]);
            // 只要有任意阻碍者能比玩家更早或同时到达终点，玩家就无法逃脱
            if (ghostDist <= playerDist) {
                return false;
            }
        }

        return true;
    }

    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }


    /**
     * 785. 判断二分图
     * @param graph graph
     * @return ans
     */
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        // 0: 未染色, 1: 红色, -1: 蓝色
        int[] color = new int[n];

        for (int i = 0; i < n; i++) {
            // 图可能不连通，跳过已染色的连通分量
            if (color[i] != 0) continue;
            // 从节点 i 开始染色，默认先染成 1
            if (!isBipartiteBfs(graph, color, i, 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean isBipartiteBfs(int[][] graph, int[] color, int u, int c) {
        color[u] = c;
        for (int v : graph[u]) {
            if (color[v] == c) {
                // 相邻节点同色，不是二分图
                return false;
            }
            if (color[v] == 0 && !isBipartiteBfs(graph, color, v, -c)) {
                // 未染色节点尝试染成相反颜色 -c，若失败则向上传递 false
                return false;
            }
        }
        return true;
    }


    /**
     * 766. 托普利茨矩阵
     * @param matrix matrix
     * @return ans
     */
    public boolean isToeplitzMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        if (m == 1 || n == 1) return true;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] != matrix[i-1][j-1]) return false;
            }
        }
        return true;
    }

    /**
     * 764. 最大加号标志
     * @param n n
     * @param mines mines
     * @return ans
     */
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        // 1. 合并 grid 和 dp：普通格子设为 n，地雷设为 0
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], n);
        }
        for (int[] m : mines) {
            dp[m[0]][m[1]] = 0;
        }
        // 其实想法是预先计算每个单元格，上下左右的单元格延展1的格式，然后区最小的，这里做了写压缩
        // 2. 按行扫描：用 count 分别替代 left[][] 和 right[][]
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) { // 替代 left[i][j]
                count = (dp[i][j] == 0) ? 0 : count + 1;
                dp[i][j] = Math.min(dp[i][j], count);
            }
            count = 0;
            for (int j = n - 1; j >= 0; j--) { // 替代 right[i][j]
                count = (dp[i][j] == 0) ? 0 : count + 1;
                dp[i][j] = Math.min(dp[i][j], count);
            }
        }

        // 3. 按列扫描：用 count 分别替代 up[][] 和 down[][]，顺便统计最大值
        int ans = 0;
        for (int j = 0; j < n; j++) {
            int count = 0;
            for (int i = 0; i < n; i++) { // 替代 up[i][j]
                count = (dp[i][j] == 0) ? 0 : count + 1;
                dp[i][j] = Math.min(dp[i][j], count);
            }
            count = 0;
            for (int i = n - 1; i >= 0; i--) { // 替代 down[i][j]
                count = (dp[i][j] == 0) ? 0 : count + 1;
                dp[i][j] = Math.min(dp[i][j], count);
                // 四个方向都取完 min 后，此时 dp[i][j] 就是最终阶数
                ans = Math.max(ans, dp[i][j]);
            }
        }

        return ans;
    }

    /**
     * 743. 网络延迟时间
     * @param times times
     * @param n n
     * @param k k
     * @return ans
     */
    public int networkDelayTime(int[][] times, int n, int k) {
        // 1. 建图
        List<int[]>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : times) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
        }

        // 2. 初始化 dist 数组与优先队列
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // 堆中元素为 [node, current_dist]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{k, 0});

        // 3. Dijkstra 扩展
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int u = cur[0], d = cur[1];

            if (d > dist[u]) continue;

            for (int[] neighbor : graph[u]) {
                int v = neighbor[0], w = neighbor[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        // 4. 计算结果
        int maxDelay = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            maxDelay = Math.max(maxDelay, dist[i]);
        }

        return maxDelay;
    }

    /**
     *  733. 图像渲染
     * @param image image
     * @param sr sr
     * @param sc sc
     * @param color color
     * @return ans
     */
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] == color) return image;
        floodFillDfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }

    private void floodFillDfs(int[][] image, int sr, int sc, int color, int source) {
        if (sr < 0 || sr >= image.length || sc < 0 || sc >= image[0].length) return;
        if (image[sr][sc] != source) return;
        image[sr][sc] = color;
        for (int[] ints : DIRECTIONS4) {
            floodFillDfs(image, sr + ints[0], sc + ints[1], color, source);
        }
    }

    /**
     * 721. 账户合并
     * @param accounts a
     * @return ans
     */
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        Map<String, String> emailToName = new HashMap<>();
        Map<String, Integer> emailToId = new HashMap<>();
        int emailCount = 0;

        // 1. 为每个唯一邮箱分配 ID，并建立 email -> name 的映射
        for (List<String> account : accounts) {
            String name = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToName.put(email, name);
                if (!emailToId.containsKey(email)) {
                    emailToId.put(email, emailCount++);
                }
            }
        }

        // 2. 初始化并查集
        UnionFind uf = new UnionFind(emailCount);

        // 3. 将同一账户中的所有邮箱连通（以第一个邮箱作为代表元）
        for (List<String> account : accounts) {
            String firstEmail = account.get(1);
            int firstId = emailToId.get(firstEmail);
            for (int i = 2; i < account.size(); i++) {
                String nextEmail = account.get(i);
                int nextId = emailToId.get(nextEmail);
                uf.union(firstId, nextId);
            }
        }

        // 4. 按并查集的根节点 ID 对邮箱进行分组
        Map<Integer, List<String>> rootToEmails = new HashMap<>();
        for (String email : emailToId.keySet()) {
            int rootId = uf.find(emailToId.get(email));
            rootToEmails.computeIfAbsent(rootId, k -> new ArrayList<>()).add(email);
        }

        // 5. 组装结果：排序邮箱列表并在头部加上姓名
        List<List<String>> result = new ArrayList<>();
        for (List<String> emails : rootToEmails.values()) {
            Collections.sort(emails); // 字典序排序
            String name = emailToName.get(emails.get(0));
            List<String> mergedAccount = new ArrayList<>();
            mergedAccount.add(name);
            mergedAccount.addAll(emails);
            result.add(mergedAccount);
        }

        return result;
    }

    /**
     * 688. 骑士在棋盘上的概率
     * @param n n
     * @param k k
     * @param row row
     * @param column column
     * @return ans
     */
    public double knightProbability(int n, int k, int row, int column) {
        // memo[r][c][step] 表示从坐标 (r, c) 出发、还需移动 step 步时留在棋盘上的概率
        double[][][] memo = new double[n][n][k + 1];
        return knightProbabilityDfs(n, k, row, column, memo);
    }

    // 骑士 8 个方向的相对坐标偏移量
    private static final int[][] DIRECTIONS8 = {
            {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
            {1, -2}, {1, 2}, {2, -1}, {2, 1}
    };

    private double knightProbabilityDfs(int n, int k, int r, int c, double[][][] memo) {
        // 1. 越界检查：一旦离开棋盘，该条路径存活概率为 0
        if (r < 0 || r >= n || c < 0 || c >= n) {
            return 0.0;
        }
        // 2. 终止条件：走完 k 步且未出界，说明成功存活，概率为 1
        if (k == 0) {
            return 1.0;
        }
        // 3. 命中缓存：直接返回已知结果，避免重复计算
        if (memo[r][c][k] > 0) {
            return memo[r][c][k];
        }

        // 4. 遍历 8 个可能的移动方向，累加后一步的存活概率
        double totalProb = 0.0;
        for (int[] dir : DIRECTIONS8) {
            int nextR = r + dir[0];
            int nextC = c + dir[1];
            // 选择各个方向的概率均为 1/8
            totalProb += knightProbabilityDfs(n, k - 1, nextR, nextC, memo) / 8.0;
        }

        // 5. 存入记忆化数组并返回
        memo[r][c][k] = totalProb;
        return totalProb;
    }

    /**
     * 684. 冗余连接
     * 【题目解析与核心思想：并查集 (Union-Find)】
     * 1. 问题本质：
     *    在一个 N 个节点、N 条边的连通无向图中，找到那条导致“出环”的冗余边。
     * 2. 核心思路：
     *    - 初始时，将所有节点看作互不相连的独立集合（每个节点的根节点是自己）。
     *    - 按顺序遍历每一条边 [node1, node2]：
     *      a) 分别查找 node1 和 node2 的根节点（即它们各自所在的集合/圈子）：
     *         - 如果两者的【根节点相同】：说明在连入这条边之前，node1 和 node2 已经通过其他节点连通了。
     *           此时再加这条边就会形成一个“环”，因此这条边就是导致冗余的边，直接返回！
     *         - 如果两者的【根节点不同】：说明它们还未连通，调用 union 方法将它们合并为一个集合。
     * 3. 关键优化（路径压缩 Path Compression）：
     *    - 在 find 查找根节点时，递归地将沿途所有节点的父节点直接指向最终的根节点，
     *      防止树结构退化成链表，使后续查找操作的时间复杂度接近 O(1)。
     * 复杂度：
     * - 时间复杂度: O(N * α(N)) ≈ O(N)，单次查找/合并近乎 O(1)。
     * - 空间复杂度: O(N)，用于存储 parent 数组。
     * @param edges edges
     * @return ans
     */
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent684 = new int[n + 1];

        // 初始化：每个节点的根节点是它自己
        for (int i = 1; i <= n; i++) {
            parent684[i] = i;
        }

        // 遍历每条边
        for (int[] edge : edges) {
            int node1 = edge[0];
            int node2 = edge[1];

            // 如果两个节点已经在同一个集合中，说明这条边导致了环
            if (find(node1) == find(node2)) {
                return edge;
            } else {
                // 否则将两个节点所在的集合合并
                union(node1, node2);
            }
        }

        return new int[0];
    }

    // 存储父节点数组
    private int[] parent684;

    // 查找节点的根节点（带路径压缩优化）
    private int find(int node) {
        if (parent684[node] != node) {
            parent684[node] = find(parent684[node]); // 路径压缩
        }
        return parent684[node];
    }

    // 合并两个节点所在的集合
    private void union(int node1, int node2) {
        int root1 = find(node1);
        int root2 = find(node2);
        if (root1 != root2) {
            parent684[root1] = root2;
        }
    }


    /**
     * 661. 图片平滑器
     * @param img img
     * @return ans
     */
    public int[][] imageSmoother(int[][] img) {
        int m = img.length, n = img[0].length;
        int[][] sum = new int[m + 1][n + 1];

        // 1. 构建二维前缀和数组
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[i + 1][j + 1] = sum[i][j + 1] + sum[i + 1][j] - sum[i][j] + img[i][j];
            }
        }

        int[][] res = new int[m][n];
        // 2. 利用前缀和计算 3x3 区域和
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int r1 = Math.max(0, i - 1), c1 = Math.max(0, j - 1);
                int r2 = Math.min(m - 1, i + 1), c2 = Math.min(n - 1, j + 1);

                // 求解子矩阵和：sum[r2+1][c2+1] - sum[r1][c2+1] - sum[r2+1][c1] + sum[r1][c1]
                int totalSum = sum[r2 + 1][c2 + 1] - sum[r1][c2 + 1] - sum[r2 + 1][c1] + sum[r1][c1];
                int count = (r2 - r1 + 1) * (c2 - c1 + 1);

                res[i][j] = totalSum / count;
            }
        }
        return res;
    }



    public int findCircleNum(int[][] isConnected) {
        int cities = isConnected.length;
        boolean[] visited = new boolean[cities];
        int provinces = 0;
        for (int i = 0; i < cities; i++) {
            if (!visited[i]) {
                dfs(isConnected, visited, cities, i);
                provinces++;
            }
        }
        return provinces;
    }

    public void dfs(int[][] isConnected, boolean[] visited, int cities, int i) {
        for (int j = 0; j < cities; j++) {
            if (isConnected[i][j] == 1 && !visited[j]) {
                visited[j] = true;
                dfs(isConnected, visited, cities, j);
            }
        }
    }


    /**
     * 576. Out of Boundary Paths
     * 定义 dp[i][j][k] 表示球移动 i 次之后位于坐标 (j,k) 的路径数量。当 i=0 时，球一定位于起始坐标 (startRow,startColumn)
     * 因此动态规划的边界情况是：dp[0][startRow][startColumn]=1，当 (j,k) != (startRow,startColumn) 时有 dp[0][j][k]=0
     * 当 0≤j′<m 且 0≤k′<n 时，球在移动 i+1 次之后没有出界，将 dp[i][j][k] 的值加到 dp[i+1][j′][k′]；
     * 否则，球在第 i+1 次移动之后出界，将 dp[i][j][k] 的值加到出界的路径数。
     * 注意到 dp[i][][] 只在计算 dp[i+1][][] 时会用到，因此可以将 dp 中的移动次数的维度省略，将空间复杂度优化到 O(m×n)
     * @param m m
     * @param n n
     * @param maxMove maxMove
     * @param startRow startRow
     * @param startColumn startColumn
     * @return ans
     */
    public int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        final int MOD = 1000000007;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int outCounts = 0;
        int[][] dp = new int[m][n];
        dp[startRow][startColumn] = 1;
        for (int i = 0; i < maxMove; i++) {
            int[][] dpNew = new int[m][n];
            for (int j = 0; j < m; j++) {
                for (int k = 0; k < n; k++) {
                    int count = dp[j][k];
                    if (count <= 0) continue;
                    for (int[] direction : directions) {
                        int j1 = j + direction[0], k1 = k + direction[1];
                        if (j1 >= 0 && j1 < m && k1 >= 0 && k1 < n) {
                            dpNew[j1][k1] = (dpNew[j1][k1] + count) % MOD;
                        } else {
                            outCounts = (outCounts + count) % MOD;
                        }
                    }
                }
            }
            dp = dpNew;
        }
        return outCounts;
    }

    /**
     * 566. Reshape the Matrix
     * @param mat mat
     * @param r r
     * @param c c
     * @return ans
     */
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length, n = mat[0].length;
        int total = m * n;
        if (total  != r * c) return mat;
        int[][] ans = new int[r][c];
        for (int i = 0; i < total; i++) {
            ans[i/c][i % c] = mat[i/n][i %n];
        }
        return ans;
    }

    /**
     * 542. 01 矩阵
     * @param mat mat
     * @return ans
     */
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                } else {
                    ans[i][j] = -1;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int x = cur[0];
            int y = cur[1];
            for (int k = 0; k < 4; k++) {
                int nx = x + DIRECTIONS4[k][0];
                int ny = y + DIRECTIONS4[k][1];
                if (nx >= 0 && nx < m && ny >= 0 && ny < n && ans[nx][ny] == -1) {
                    ans[nx][ny] = ans[x][y] + 1;
                    // 新增之后，继续遍历
                    queue.offer(new int[]{nx, ny});
                }
            }
        }
        return ans;
    }

    public int[][] updateMatrixDP(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] ans = new int[m][n];
        int INF = m + n; // 安全上限，避免 Integer.MAX_VALUE + 1 溢出

        // 初始化：0 保持 0，1 先置为 INF
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                ans[i][j] = mat[i][j] == 0 ? 0 : INF;

        // 第一遍：上、左
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    if (i > 0)     ans[i][j] = Math.min(ans[i][j], ans[i - 1][j] + 1);
                    if (j > 0)     ans[i][j] = Math.min(ans[i][j], ans[i][j - 1] + 1);
                }
            }
        }

        // 第二遍：下、右
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (mat[i][j] == 1) {
                    if (i < m - 1) ans[i][j] = Math.min(ans[i][j], ans[i + 1][j] + 1);
                    if (j < n - 1) ans[i][j] = Math.min(ans[i][j], ans[i][j + 1] + 1);
                }
            }
        }
        return ans;
    }



    /**
         * 529. 扫雷游戏 529. Minesweeper
         * @param board board
         * @param click click
         * @return ans
         */
    public char[][] updateBoard(char[][] board, int[] click) {
       if(board[click[0]][click[1]] == 'M') {
           board[click[0]][click[1]] = 'X';
           return board;
       }
        updateBoard(board, click[0],click[1]);
       return board;
    }

    public void updateBoard(char[][] board, int i, int j) {
        if (board[i][j] != 'E' ) return;
        // 设置为 空格 避免被重复查找
        board[i][j] = ' ';
        // 8个方向雷的数量
        int cnt = 0;
        for (int[] ints : direction) {
          int i1 = i + ints[0];
          int j1 = j + ints[1];
          if (i1 < 0 || i1 == board.length || j1 < 0 || j1 == board[0].length ) continue;
          if ( board[i1][j1] =='M') cnt++;
        }
        // 如果周边没有雷，需要递归查找E的空格
        if (cnt == 0) {
            for (int[] ints : direction) {
                int i1 = i + ints[0];
                int j1 = j + ints[1];
                if (i1 < 0 || i1 == board.length || j1 < 0 || j1 == board[0].length ) continue;
                updateBoard(board, i1, j1);
            }
        }
        // 如果8 个方向都没有雷，可以设置为B，否则显示数量
        if (cnt == 0) {
            board[i][j] = 'B';
        } else {
            board[i][j] = (char)(cnt + '0');
        }
    }


    /**
     * 310. 最小高度树
     * <a href="https://leetcode.cn/problems/minimum-height-trees/description/">310. 最小高度树</a>
     * @param n n
     * @param edges edges
     * @return ans
     */
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> ans = new ArrayList<Integer>();
        if (n == 1) {
            ans.add(0);
            return ans;
        }
        List<Integer>[] adj = new List[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        int[] parents = new int[n];
        Arrays.fill(parents, -1);
        //   找到与节点 0 最远的节点 x
        int x = findLongestNode(0, parents, adj);
        // 找到与节点 x 最远的节点 y
        int y = findLongestNode(x, parents, adj);
        // 求出节点 x 到节点 y 的路径
        List<Integer> path = new ArrayList<>();
        parents[x] = -1;
        while(y != -1) {
            path.add(y);
            y = parents[y];
        }
        int m = path.size();
        if ((m & 1) == 0 ) {
            ans.add(path.get(m/2 - 1));
        }
        ans.add(path.get(m/2));
        return ans;
    }

    /**
     *  找到最远的节点
     *  广度搜索，最后访问到就是最远路径的节点
     * @param u u
     * @param parent parent
     * @param adj edges
     * @return ans
     */
    public int findLongestNode(int u, int[] parent, List<Integer>[] adj) {
        int n  = adj.length;
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visit = new boolean[n];
        queue.offer(u);
        visit[u] = true;
        int node = -1;
        while(!queue.isEmpty()) {
            int cur = queue.poll();
            node = cur;
            for (int v : adj[cur]) {
                if (!visit[v]) {
                    visit[v] = true;
                    parent[v] = cur;
                    queue.offer(v);

                }
            }
        }
        return node;
    }


        public List<Integer> numIslands2(int m, int n, int[][] positions) {
        com.okayjam.code.leetcode.UnionFind unionFind = new com.okayjam.code.leetcode.UnionFind(m * n);
        boolean[] visited = new boolean[m * n];

        List<Integer> res = new ArrayList<>();
        for (int[] position : positions) {
            int x = position[0];
            int y = position[1];
            int index = x * n + y;
            if (visited[index]) {res.add(unionFind.getCount());continue;}
            visited[index] = true;
            // 把水变成陆地，连通分量个数加 1
            unionFind.addCount();
            for (int[] direction : DIRECTIONS4) {
                int newX = x + direction[0];
                int newY = y + direction[1];
                int newIndex = newX * n + newY;
                if (inArea(newX, newY, m, n ) && visited[newIndex] && !unionFind.isConnected(index, newIndex))  {
                    unionFind.union(index, newIndex);
                }
            }
            res.add(unionFind.getCount());
        }
        return res;
    }

    public boolean inArea(int x, int y, int m, int n) {
        return 0 <= x && x < m && 0 <= y && y < n;
    }


    /**
     * 289. 生命游戏
     * <a href="https://leetcode.cn/problems/game-of-life/">289. 生命游戏</a>
     * @param board input
     */
    public void gameOfLife(int[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                int count1 = 0;
                for (int[] ints : direction) {
                    int i1 = ints[0] + i;
                    int j1 = ints[1] + j;
                    if (i1 <0 || i1 >= board.length || j1 <0 || j1 >= board[0].length
                            || (board[i1][j1] == 0)  || board[i1][j1] == 3) {
                        continue;
                    }
                    count1++;
                    if (count1 > 3) {
                        break;
                    }
                }
                if (board[i][j] == 0) {
                    if (count1 ==3) board[i][j] =3;
                } else if (count1 <2  || count1 >3) {
                    board[i][j] = 2;
                }
            }
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 2) {
                    board[i][j] = 0;
                } else if(board[i][j] == 3) {
                    board[i][j] = 1;
                }
            }
        }
    }


    public void wallsAndGates(int[][] rooms) {
        int m = rooms.length;
        int n = rooms[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rooms[i][j] == 0) {
                    wallsAndGatesDfs(rooms, i, j, 0);
                }
            }
        }
    }
    public void wallsAndGatesDfs(int[][] rooms, int i, int j, int distance ) {
        if (i <0 || i>= rooms.length || j <0 || j >= rooms[0].length || rooms[i][j]  == -1 || (rooms[i][j] <= distance && rooms[i][j] !=0)) {
            return;
        }
        // 遍历到其他门的
        if (rooms[i][j] == 0 && distance != 0) return;
        rooms[i][j] = distance++;
        wallsAndGatesDfs(rooms, i-1, j, distance );
        wallsAndGatesDfs(rooms, i+1, j, distance);
        wallsAndGatesDfs(rooms, i, j-1, distance);
        wallsAndGatesDfs(rooms, i, j+1, distance);
    }

    /**
     * 277. 搜寻名人
     * <a href="https://leetcode.cn/problems/find-the-celebrity">277. 搜寻名人</a>
     * @param n n
     * @return ans
     */
    public int findCelebrity(int n) {
        int candidate = 0;
        // 同通过这一步可以定位出
        for (int i = 0; i < n; i++) {
            if (knows(candidate, i)) {
                candidate = i;
            }
        }
        if (isCelebrity(candidate, n)) {
            return candidate;
        }
        return -1;
    }

    private boolean isCelebrity(int i, int n) {
        for (int j = 0; j < n; j++) {
            if (i == j) continue;
            if (knows(i, j) || !knows(j, i)) {
                return false;
            }
        }
        return true;
    }
    boolean knows(int i, int j) {return true;}


    /**
     * 253. 会议室 II
     * <a href="https://leetcode.cn/problems/meeting-rooms-ii/">253. 会议室 II</a>
     * @param intervals 会议时间
     * @return ans
     */
    public int minMeetingRooms(int[][] intervals) {
        int ans = 0;
        int [] start = new int[intervals.length];
        int [] end = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int endPoint = 0;
        for (int startPoint = 0; startPoint < intervals.length; startPoint++) {
            // 如果进入点大于当前的结束点，可以使用之前的房间，房子数量不变（-1因为下面会+1）
            if (start[startPoint] >= end[endPoint]) { ans--;endPoint++;}
            ans++;
        }
        return ans;
    }


    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        for (int i = 0; i < intervals.length - 1; i++) {
            int j = i + 1;
            if (intervals[i][1] > intervals[j][0]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 240. 搜索二维矩阵 II
     * https://leetcode.cn/problems/search-a-2d-matrix-ii/description/
     *
     * @param matrix matrix
     * @param target target
     * @return ans
     */
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int i = m - 1, j = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] == target) {
                return true;
            }
            if (matrix[i][j] < target) {
                j++;
            } else if (matrix[i][j] > target) {
                i--;
            }
        }
        return false;
    }

    /**
     * https://leetcode.cn/problems/maximal-square/description/
     *
     * @param matrix
     * @return
     */
    public int maximalSquare(char[][] matrix) {
        int ans = 0;
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0)
                    dp[i][j] = matrix[i][j] - '0';
                else if (matrix[i][j] == '1')
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j], dp[i][j - 1]), dp[i - 1][j - 1]) + 1;
                ans = Math.max(ans, dp[i][j]);
            }
        }
        return ans * ans;
    }


    List<Integer> findOrderAns = new ArrayList<>();

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        visited2 = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            edges.get(prerequisite[1]).add(prerequisite[0]);
        }
        for (int i = 0; i < numCourses && valid; i++) {
            if (visited2[i] == 0) {
                findOrderDfs(i);
            }
        }
        Collections.reverse(findOrderAns);
        return !valid ? new int[0] : findOrderAns.stream().mapToInt(v -> v).toArray();
    }

    public void findOrderDfs(int u) {
        visited2[u] = 1;
        for (int v : edges.get(u)) {
            if (visited2[v] == 0) {
                findOrderDfs(v);
                if (!valid) {
                    return;
                }
            } else if (visited2[v] == 1) {
                valid = false;
                return;
            }
        }
        findOrderAns.add(u);
        visited2[u] = 2;
    }


    int[] visited2;
    List<List<Integer>> edges = new ArrayList<>();
    boolean valid = true;

    /**
     * 207. 课程表
     * https://leetcode.cn/problems/course-schedule/description/
     *
     * @param numCourses
     * @param prerequisites
     * @return
     */
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        visited2 = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            edges.get(prerequisite[1]).add(prerequisite[0]);
        }
        for (int i = 0; i < numCourses && valid; i++) {
            if (visited2[i] == 0) {
                canFinishDfs(i);
            }
        }
        return valid;
    }

    public void canFinishDfs(int u) {
        visited2[u] = 1;
        for (int v : edges.get(u)) {
            if (visited2[v] == 0) {
                canFinishDfs(v);
                if (!valid) {
                    return;
                }
            } else if (visited2[v] == 1) {
                valid = false;
                return;
            }
        }
        visited2[u] = 2;
    }


    /**
     * 133. 克隆图
     * https://leetcode.cn/problems/clone-graph/
     *
     * @param node
     * @return
     */
    private Map<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {
        if (node == null) return null;
        if (visited.containsKey(node)) return visited.get(node);
        Node cloneNode = new Node(node.val, new ArrayList<>());
        visited.put(node, cloneNode);
        for (Node neighbor : node.neighbors) {
            cloneNode.neighbors.add(cloneGraph(neighbor));
        }
        return cloneNode;
    }

    /**
     * https://leetcode.cn/problems/valid-sudoku/
     * 36. 有效的数独
     *
     * @param board
     * @return
     */
    public boolean isValidSudoku(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            int[] temp = new int[9];
            for (int j = 0; j < n; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                if (temp[board[i][j] - '1'] != 0) {
                    return false;
                }
                temp[board[i][j] - '1']++;
            }
        }
        for (int i = 0; i < n; i++) {
            int[] temp = new int[9];
            for (int j = 0; j < m; j++) {
                if (board[j][i] == '.') {
                    continue;
                }
                if (temp[board[j][i] - '1'] != 0) {
                    return false;
                }
                temp[board[j][i] - '1']++;
            }
        }
        for (int i = 0; i < m; i = i + 3) {
            for (int j = 0; j < n; j = j + 3) {
                int[] temp = new int[10];
                for (int k = i; k < i + 3; k++) {
                    for (int l = j; l < j + 3; l++) {
                        if (board[k][l] == '.') {
                            continue;
                        }
                        if (temp[board[k][l] - '1'] != 0) {
                            return false;
                        }
                        temp[board[k][l] - '1']++;
                    }
                }
            }
        }
        return true;
    }

    /**
     * 79. 单词搜索
     * https://leetcode.cn/problems/word-search/
     *
     * @param board
     * @param word
     * @return
     */
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    boolean f = exist(board, word, i, j, 0);
                    if (f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean exist(char[][] board, String word, int row, int col, int idex) {
        if (row < 0 || row > board.length - 1 || col < 0 || col > board[0].length - 1 || board[row][col] != word.charAt(idex)) {
            return false;
        }
        if (idex == word.length() - 1) {
            return true;
        }
        idex++;
        return exist(board, word, row - 1, col, idex) || exist(board, word, row + 1, col, idex)
                || exist(board, word, row, col - 1, idex) || exist(board, word, row, col + 1, idex);
    }


    public int minimumTotal(List<List<Integer>> triangle) {
        int m = triangle.size();
        int[] prev = new int[m];
        int[] curv = new int[m];
        prev[0] = curv[0] = triangle.get(0).get(0);
        int min = curv[0];
        for (int i = 1; i < m; i++) {
            List<Integer> row = triangle.get(i);
            for (int j = 0; j < row.size(); j++) {
                if (j == 0) {
                    curv[j] = prev[j] + row.get(j);
                    min = curv[j];
                } else if (j == row.size() - 1) {
                    curv[j] = prev[j - 1] + row.get(j);
                } else {
                    curv[j] = Math.min(prev[j - 1], prev[j]) + row.get(j);
                }
                min = Math.min(min, curv[j]);
            }
            int[] temp = prev;
            prev = curv;
            curv = temp;
        }
        return min;
    }

    /**
     * 130. 被围绕的区域
     * https://leetcode.cn/problems/surrounded-regions/
     *
     * @param board
     */
    public void solve(char[][] board) {
        int m = board.length;
        if (m == 0) return;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            solveDfs(board, i, 0);
            solveDfs(board, i, n - 1);
        }
        for (int i = 1; i < n - 1; i++) {
            solveDfs(board, 0, i);
            solveDfs(board, m - 1, i);
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'A') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }

    public void solveDfs(char[][] board, int i, int j) {
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != 'O') {
            return;
        }
        board[i][j] = 'A';
        solveDfs(board, i, j + 1);
        solveDfs(board, i, j - 1);
        solveDfs(board, i - 1, j);
        solveDfs(board, i + 1, j);
    }


    /**
     * 695. 岛屿的最大面积
     * <a href="https://leetcode.cn/problems/max-area-of-island/">695. 岛屿的最大面积</a>
     *
     * @param grid grid
     * @return ans
     */
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int re = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int t = maxAreaOfIslandDfs(grid, i, j);
                    if (t > re) {
                        re = t;
                    }
                }
            }
        }
        return re;
    }

    private int maxAreaOfIslandDfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return 0;
        }
        if (grid[r][c] != 1) {
            return 0;
        }
        grid[r][c] = '2';
        int re = 1;
        re += maxAreaOfIslandDfs(grid, r + 1, c);
        re += maxAreaOfIslandDfs(grid, r - 1, c);
        re += maxAreaOfIslandDfs(grid, r, c - 1);
        re += maxAreaOfIslandDfs(grid, r, c + 1);
        return re;
    }


    /**
     * 463. 岛屿的周长
     * <a href="https://leetcode.cn/problems/island-perimeter/">463. 岛屿的周长</a>
     * 第一种检查四个方向的情况
     * 后面有一种更好的写法，检查有相连的领边，减少了两个方向
     * @param grid grid
     * @return ans
     */
    public int islandPerimeter1(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int re = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    re += isWater(grid, i - 1, j);
                    re += isWater(grid, i + 1, j);
                    re += isWater(grid, i, j - 1);
                    re += isWater(grid, i, j + 1);
                }
            }
        }
        return re;
    }

    public int isWater(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return 1;
        }
        if (grid[r][c] != 1) {
            return 1;
        }
        return 0;
    }

    public int islandPerimeter(int[][] grid) {
        // 举例推导出公式 res = 4 * 岛屿格子数量 - 2 * 岛屿格子之间的相邻边
        // 每个格子4条边，只要有相邻的格子，那么旧会少2条边
        int m = 0, n= 0;
        if(grid == null || (m = grid.length) == 0 || (n = grid[0].length) == 0) return 0;

        int count = 0; // 岛屿格子数量
        int edge = 0; // 岛屿格子之间的相邻边
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 0) continue;
                count++;
                // 判断右边是不是 陆地格子
                if(j+1 < n && grid[i][j+1] == 1)    edge++;
                // 判断下面是不是 陆地格子
                if(i+1 < m && grid[i+1][j] == 1)    edge++;
            }
        }
        return 4 * count - 2 * edge;
    }


    /**
     * 200. 岛屿数量
     * <a href="https://leetcode.cn/problems/number-of-islands/">200. 岛屿数量</a>
     *
     * @param grid grid
     * @return ans
     */
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int re = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    re++;
                    dfs(grid, i, j);
                }
            }
        }
        return re;
    }

    public void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return;
        }
        if (grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '2';
        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c - 1);
        dfs(grid, r, c + 1);
    }


    public static class Node {
        public int val;
        public List<Node> neighbors;

        public Node() {
            val = 0;
            neighbors = new ArrayList<Node>();
        }

        public Node(int _val) {
            val = _val;
            neighbors = new ArrayList<Node>();
        }

        public Node(int _val, ArrayList<Node> _neighbors) {
            val = _val;
            neighbors = _neighbors;
        }
    }

}

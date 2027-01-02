package com.okayjam.code.leetcode;


import java.util.*;
import java.util.stream.Collectors;

/**
 * @author Chen weiguang chen2621978@gmail.com
 * @date 2022/07/03 10:18
 **/
public class ArrayString {
    public static void main(String[] args) {
        System.out.println("Default main method!");
//        int[] nums = new int[]{100,4,200,1,3,2};
//        System.out.println(new ArrayString().longestConsecutive(nums));
//        System.out.println(Arrays.toString(new ArrayString().twoSum(new int[]{100, 4, 200, 1, 3, 2}, 9)));
//        System.out.println(Arrays.toString(new ArrayString().plusOne(new int[]{9})));
//        System.out.println((new ArrayString().candy(new int[]{1,2,3})));
//        System.out.println((new ArrayString().threeSumClosest(new int[]{-1,2,1,-4},  1)));
//        System.out.println(new ArrayString().search(new int[]{4,5,6,7,0,1,2},  0));
//        System.out.println(new ArrayString().combinationSum2(new int[]{1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}, 27));
//        System.out.println(new ArrayString().combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8));
//        System.out.println(new ArrayString().firstMissingPositive(new int[]{3, 4, -1, 1}));
//        System.out.println(new ArrayString().multiply("123", "456"));
//        System.out.println(new ArrayString().permuteUnique(new int[]{1,1,3}));
//        System.out.println(new ArrayString().myPow(2.0000, -2147483648));
//        System.out.println(new ArrayString().uniquePaths(3, 7));
//        new ArrayString().sortColors(new int[] {2,0,2,1,1,0});
//        System.out.println(new ArrayString().combine(4, 2));
//        System.out.println(new ArrayString().canCompleteCircuit1(new int[] {5,1,2,3,4}, new int[]{4,4,1,5,1}));
//        System.out.println(new ArrayString().findMin(new int[] {2,2,1,1,2}));
//        System.out.println(new ArrayString().largestNumber(new int[] {3,30,34,5,9}));
//        System.out.println(new ArrayString().rob(new int[] {2,7,9,3,1}));
//        System.out.println(new ArrayString().findKthLargest(new int[] {3,2,1,5,6,4}, 2));
//        System.out.println(new ArrayString().combinationSum3(3,9));
//        System.out.println(new ArrayString().containsNearbyAlmostDuplicate(new int[] {1,5,9,1,5,9}, 2, 3));
//        System.out.println(new ArrayString().containsNearbyAlmostDuplicate(new int[] {8,7,15,1,6,1,9,15}, 1, 3));
//        System.out.println(new ArrayString().computeArea(-3, 0, 3, 4, 0, -1, 9, 2));
//        System.out.println(new ArrayString().maxSlidingWindow(new int[] {1,3,1,2,0,5}, 3));
//        System.out.println(new ArrayString().numSquares(13));
//          new ArrayString().moveZeroes(new int[] {0,1,0,3,12});
//        System.out.println(new ArrayString().canWin("+++++"));
//        System.out.println(new ArrayString().lengthOfLIS(new int[] {0,8,9,4,2}));
//        System.out.println(Arrays.toString(new ArrayString().findErrorNums(new int[] {3, 2, 2})));
//        System.out.println(Arrays.toString(new ArrayString().smallerNumbersThanCurrent(new int[] {8,1,2,2,3})));
//        System.out.println(new ArrayString().buildArray(new int[] {1, 2, 3}, 3));
//        System.out.println(new ArrayString().canBeEqual("abcd", "dacb"));
//        System.out.println(new ArrayString().lastStoneWeight(new  int[]{2,7,4,1,8,1}));
//        System.out.println(new ArrayString().canReach("01111010111101110110111011110", 2,2));
//        System.out.println(new ArrayString().bulbSwitch(5));
//        System.out.println(new ArrayString().coinChange(new int[]{186,419,83,408}, 6249));
//          new ArrayString().wiggleSort2(new int[]{1,3,2,2,3,2});
//        System.out.println( new ArrayString().canMeasureWater(3,5,4));
//        System.out.println( new ArrayString().largestDivisibleSubset(new int[]{1,2,4,8}));
//        System.out.println( new ArrayString().kSmallestPairs(new int[]{1,7,11}, new int[] {2,4,6}, 3));
//        System.out.println( new ArrayString().integerReplacement(7));
//        System.out.println( new ArrayString().toHex(26));
//        System.out.println(Arrays.deepToString(new ArrayString().reconstructQueue(
//                new int[][] {new int[] {7, 0}, new int[] {4, 4}, new int[] {7, 1}, new int[] {5, 0}, new int[] {6, 1},
//                        new int[] {5, 2}})));
//        new ArrayString().findDuplicates(new int[]{4,3,2,7,8,2,3,1});
//        System.out.println(new ArrayString().findSubsequences(new int[]{4,6,7,7}));
//        System.out.println(new ArrayString().leastInterval(new char[]{'B','C','D','A','A','A','A','G'}, 1));
//        System.out.println(new ArrayString().findClosestElements(new int[]{0,1,1,1,2,3,6,7,8,9}, 9, 4));
//        System.out.println(new ArrayString().isPossible(new int[]{1,2,3,3,4,5}));
//        System.out.println(new ArrayString().findNumberOfLIS(new int[]{1,2,4,3,5,4,7,2}));
//        System.out.println(new ArrayString().maximumSwap(2736));
//        System.out.println(new ArrayString().countPrimeSetBits(6,10));
        System.out.println(new ArrayString().numFriendRequests(new int[]{108,115,5,24,82}));

     }

    public boolean isPrimes(int n) {
        if (n==1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void reverse(int[] nums, int s, int e) {
        while (s < e) {
            swap(nums, s, e);
            s++;
            e--;
        }
    }

    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    /**
     * 837. 新 21 点
     * @param n n
     * @param k k
     * @param maxPts m
     * @return ans
     */
    public double new21Game(int n, int k, int maxPts) {
        // 特判：k == 0 开局即停且 0 <= n；n >= k - 1 + maxPts 时最大可能得分也不会超过 n
        if (k == 0 || n >= k - 1 + maxPts) {
            return 1.0;
        }

        // 长度开到 k + maxPts，覆盖 [0, k - 1 + maxPts]，循环内无需越界判断
        double[] dp = new double[k + maxPts];

        // 终止态初始化：[k, n] 概率为 1.0，[n + 1, k - 1 + maxPts] 默认 0.0
        // 经上方剪枝后，保证 k >= 1 且 n <= k - 2 + maxPts，不会越界
        for (int i = k; i <= n; i++) {
            dp[i] = 1.0;
        }

        // 初始窗口 [k, k - 1 + maxPts] 内 1.0 的个数
        double windowSum = n - k + 1;

        for (int i = k - 1; i >= 0; i--) {
            dp[i] = windowSum / maxPts;
            // 窗口左移一格：补入刚算出的 dp[i]，踢出最右端 dp[i + maxPts]
            windowSum += dp[i] - dp[i + maxPts];
        }

        return dp[0];
    }


    /**
     * 825. 适龄的朋友
     * @param ages ages
     * @return ans
     */
    public int numFriendRequests(int[] ages) {
        int n = ages.length;
        int[] pre = new int[121];
        for (int age : ages) {
            pre[age]++;
        }
        for (int i = 1; i < pre.length; i++) {
            pre[i] += pre[i-1];
        }
        int ans = 0;
        for (int age : ages) {
            if (age < 15) continue;
            int l = age / 2 + 7;
            ans += pre[age] - pre[l] - 1;
        }
        return ans;
    }

    /**
     * 823. 带因子的二叉树
     * @param arr arr
     * @return ans
     */
    public int numFactoredBinaryTrees(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        int n = arr.length;
        int MOD = 1_000_000_007;
        long ans = 0;
        Arrays.sort(arr);
        // 记录：数值 -> 排序后的下标
        Map<Integer, Integer> indexMap = new HashMap<>((int) (n/0.75f + 1));
        for (int i = 0; i < n; i++) {
            indexMap.put(arr[i], i);
        }
        long[] dp = new long[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (arr[i] % arr[j] == 0 ) {
                    int rightVal = arr[i] / arr[j];
                    // O(1) 拿到 k
                    Integer k = indexMap.get(rightVal);
                    if (k != null) {
                        dp[i] = (dp[i] + dp[j] * dp[k]) % MOD;
                    }
                }
            }
            ans = (ans + dp[i]) % MOD;
        }
        return (int)ans;
    }

    /**
     * 826. 安排工作以达到最大收益
     * @param difficulty d
     * @param profit p
     * @param worker w
     * @return ans
     */
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int n = difficulty.length;
        int m = worker.length;
        int[][] jobs = new int[n][2];
        for (int i = 0; i < n; i++) {
            jobs[i][0] = difficulty[i];
            jobs[i][1] = profit[i];
        }
        Arrays.sort(jobs, Comparator.comparingInt(a -> a[0]));
        Arrays.sort(worker);
        int ans = 0, best = 0;
        for (int i = 0, j = 0; i < m; i++) {
            while (j < n && jobs[j][0] <= worker[i]) {
                best = Math.max(best, jobs[j][1]);
                j++;
            }
            ans += best;
        }
        return ans;
    }

    /**
     * 822. 翻转卡片游戏
     * @param fronts fronts
     * @param backs backs
     * @return ans
     */
    public int flipgame(int[] fronts, int[] backs) {
        int n = fronts.length;
        Set<Integer> same = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if (fronts[i] == backs[i]) {
                same.add(fronts[i]);
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (!same.contains(fronts[i])) {
                ans = Math.min(ans, fronts[i]);
            }
            if (same.contains(backs[i])) continue;
            ans = Math.min(ans, backs[i]);
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }

    /**
     * 813. 最大平均值和的分组
     * @param nums nums
     * @param k k
     * @return ans
     */
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        // 1. 计算前缀和（使用 double 避免后续求平均值时发生整数除法截断）
        double[] prefix = new double[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        // 2. 初始化：dp[i] 表示前 i 个元素分成当前组数的最大平均值和
        // 分成 1 组时，前 i 个元素整体求平均（分母为元素个数 i）
        double[] dp = new double[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = prefix[i] / i;
        }

        // 3. 枚举目标分组数 m（因元素全为正数，分成恰好 k 组一定比少于 k 组更优）
        for (int m = 2; m <= k; m++) {
            // 倒序枚举前 i 个元素：确保读取的 dp[j] 仍是上一轮（m-1 组）的旧值，避免状态被提前覆盖
            for (int i = n; i >= m; i--) {
                // 枚举最后一刀的切分点 j：前 j 个元素分 m-1 组，剩余 [j, i-1] 共 i-j 个元素作为第 m 组
                for (int j = m - 1; j < i; j++) {
                    dp[i] = Math.max(dp[i], dp[j] + (prefix[i] - prefix[j]) / (i - j));
                }
            }
        }
        return dp[n];
    }


    /**
     * 812. 最大三角形面积
     * @param points points
     * @return ans
     */
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        double ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    ans = Math.max(ans, calculateTriangleArea(points[i], points[j], points[k]));
                }
            }
        }
        return ans;
    }

    /**
     * 计算三个点构成的三角形面积（double[] 版本）
     *
     * @param point1 第一个点，格式为 [x1, y1]
     * @param point2 第二个点，格式为 [x2, y2]
     * @param point3 第三个点，格式为 [x3, y3]
     * @return 三角形面积（若三点共线则返回 0.0）
     */
    public static double calculateTriangleArea(int[] point1, int[] point2, int[] point3) {
        if (point1 == null || point2 == null || point3 == null ||
                point1.length < 2 || point2.length < 2 || point3.length < 2) {
            throw new IllegalArgumentException("每个点都必须包含至少 2 个坐标值 [x, y]");
        }

        // 转为 long 避免整型相乘溢出
        long x1 = point1[0], y1 = point1[1];
        long x2 = point2[0], y2 = point2[1];
        long x3 = point3[0], y3 = point3[1];

        long crossProduct = (x2 - x1) * (y3 - y1) - (y2 - y1) * (x3 - x1);

        return Math.abs(crossProduct) / 2.0;
    }

    /**
     * 799. 香槟塔
     * @param poured 倾倒香槟总杯数
     * @param query_row 杯子的位置数
     * @param query_glass 行数
     * @return ans
     */
    public double champagneTower(int poured, int query_row, int query_glass) {
        double[] dp = new double[query_row + 1];
        dp[0] = poured;

        for (int i = 0; i < query_row; i++) {
            // 从右往左原地更新，避免覆盖当前行尚未读取的 dp[j]
            for (int j = i; j >= 0; j--) {
                // 若 dp[j] <= 1.0，溢出量为 0，此时 dp[j] 会被正确重置为 0.0
                double halfOverflow = Math.max(0.0, dp[j] - 1.0) / 2.0;
                dp[j] = halfOverflow;      // 覆盖为下一行第 j 个杯子来自正上方的流入量
                dp[j + 1] += halfOverflow; // 累加为下一行第 j+1 个杯子来自左上方的流入量
            }
        }

        return Math.min(1.0, dp[query_glass]);
    }

    /**
     * 795. 区间子数组个数
     * @param nums nums
     * @param left left
     * @param right right
     * @return ans
     */
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int ans = 0;
        int lastInvalid = -1; // 最近一次“墙”（> right）的下标
        int lastValid = -1;   // 最近一次“绿灯”（在 [left, right] 内）的下标

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > right) {
                lastInvalid = i; // 遇到墙，更新墙的位置
            } else if (nums[i] >= left) {
                lastValid = i;   // 遇到绿灯，更新绿灯位置
            }
            // 如果是小于 left 的“黄灯”，两个位置都不变，直接沿用之前的状态

            // 只有当最近的绿灯在墙的右边时，才能构成合法子数组
            if (lastValid > lastInvalid) {
                ans += lastValid - lastInvalid;
            }
        }
        return ans;
    }

    /**
     * 790. 多米诺和托米诺平铺
     * @param n n
     * @return ans
     */
    public int numTilings(int n) {
        final int MOD = 1_000_000_007;
        // 第 1 列初始状态：前 0 列已铺满，第 1 列全空 (00)
        long s0 = 1; // 00: 上下均空
        long s1 = 0; // 01: 仅上满
        long s2 = 0; // 10: 仅下满
        long s3 = 0; // 11: 上下均满

        // 从第 1 列推进到第 n + 1 列
        for (int i = 1; i <= n; i++) {
            long next0 = (s0 + s3) % MOD;
            long next1 = (s0 + s2) % MOD;
            long next2 = (s0 + s1) % MOD;
            long next3 = (s0 + s1 + s2) % MOD;

            s0 = next0;
            s1 = next1;
            s2 = next2;
            s3 = next3;
        }
        // 前 n 列全满且第 n + 1 列全空，即最终答案
        return (int) s0;
    }

    /**
     * 788. 旋转数字
     * @param n n
     * @return ans
     */
    public int rotatedDigits(int n) {
        // dp[i] 表示数字 i 的旋转状态，共定义三种：
        // 0：无效数字（包含 3, 4, 7，旋转后不再是有效数字，一票否决）
        // 1：有效但不变（仅由 0, 1, 8 组成，旋转后等于自身，属于“干净的潜力股”）
        // 2：有效且不同（只含合法数字，且至少包含一位 2, 5, 6, 9，即“好数”）
        int[] dp = new int[n + 1];
        int count = 0;

        // 注意：必须从 0 开始遍历。因为后续计算 10、20 等整十数时，
        // 需要用到个位状态 dp[i % 10] 即 dp[0] 的值。
        for (int i = 0; i <= n; i++) {
            if (i < 10) {
                // 【基础状态初始化】：处理单个数字 0~9
                if (i == 0 || i == 1 || i == 8) {
                    dp[i] = 1; // 0 设为 1，确保如 20 (a=dp[2]=2, b=dp[0]=1) 能正确转移为 2
                } else if (i == 2 || i == 5 || i == 6 || i == 9) {
                    dp[i] = 2; // 旋转后发生变化，本身即为好数
                    count++;
                }
                // 其余 3, 4, 7 保持数组默认值 0（无效状态）
            } else {
                // 【状态转移】：将数字 i 拆分为「高位前缀 (i / 10)」和「个位 (i % 10)」
                int a = dp[i / 10]; // 高位前缀状态（已在之前的迭代中计算完成）
                int b = dp[i % 10]; // 个位数字状态（直接复用 0~9 的基础状态）

                // 只有当高位和个位都合法（不为 0）时，拼接后的数字才有效
                if (a >= 1 && b >= 1) {
                    // 核心转移逻辑：
                    // 1. 若 a=1 且 b=1 -> max 为 1（两部分都不变，整体依然不变）
                    // 2. 若 a 或 b 中至少有一个为 2 -> max 为 2（只要有一部分产生变化，整体就是好数）
                    dp[i] = Math.max(a, b);

                    if (dp[i] == 2) {
                        count++;
                    }
                }
                // 若 a == 0 或 b == 0，说明某一位被 3/4/7 污染，dp[i] 保持默认值 0
            }
        }
        return count;
    }

    /**
     * 781. 森林中的兔子
     * @param answers answers
     * @return ans
     */
    public int numRabbits1(int[] answers) {
        // key: 兔子回答的数字 x
        // value: 当前这种颜色【还能再容纳】几只兔子（满员为 x + 1，首只占 1 个名额，剩 x 个）
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;
        for (int answer : answers) {
            // 回答 0 说明森林里只有它自己这一种颜色，直接 +1
            if (answer == 0) {
                ans++;
                continue;
            }
            // 尝试为该回答开启新颜色组（初始剩余名额为 answer）
            // 如果已存在未满的组，putIfAbsent 会返回该组当前的剩余名额 i
            Integer i = map.putIfAbsent(answer, answer);
            if (i != null) {
                // 存在未满的同色组，当前兔子直接归入该组
                if (i == 1) {
                    // 加上当前兔子后刚好满员，移除记录（下次再遇到同回答需开新组）
                    map.remove(answer);
                } else {
                    // 剩余名额减 1
                    map.put(answer, i - 1);
                }
            } else {
                // 新开了一个颜色组，一次性把该组总人数 (answer + 1) 计入总数
                ans += (answer + 1);
            }
        }
        return ans;
    }

    public int numRabbits(int[] answers) {
        // 1. 统计每种回答出现的次数（题目限定 0 <= answers[i] < 1000）
        int[] count = new int[1000];
        for (int x : answers) {
            count[x]++;
        }

        int ans = 0;
        for (int x = 0; x < 1000; x++) {
            if (count[x] > 0) {
                /*
                 * 2. 计算至少需要几个颜色组（向上取整）：
                 * - 每组固定容量 B = x + 1（回答者自己 + 另外 x 只同色兔）
                 * - 整数除法向上取整通用公式：ceil(A / B) = (A + B - 1) / B
                 * - 代入 A = count[x], B = x + 1：
                 *   (count[x] + (x + 1) - 1) / (x + 1) = (count[x] + x) / (x + 1)
                 * - 直观理解（补齐法）：分子提前补上 x（即 容量 - 1）：
                 *   ① 刚好整除时：加上 x 也不够凑出新一组，商不变；
                 *   ② 多出哪怕 1 只：1 + x = x + 1，刚好进位 +1 组。
                 */
                int groups = (count[x] + x) / (x + 1);

                // 3. 组数 × 每组人数 = 该回答在森林中对应的最少兔子总数
                ans += groups * (x + 1);
            }
        }
        return ans;
    }

    /**
     * 779. 第K个语法符号
     * @param n n
     * @param k k
     * @return ans
     */
    public int kthGrammar(int n, int k) {
        if (n == 1) {
            return 0;
        }
        // 递归获取上一行父节点的值
        int parent = kthGrammar(n - 1, (k + 1) / 2);
        // k 为奇数保持不变，为偶数则异或 1 取反
        return (k & 1) == 1 ? parent : (parent ^ 1);
    }

    public int kthGrammar1(int n, int k) {
        // 统计 k - 1 二进制中 1 的个数，判断奇偶性
        return Integer.bitCount(k - 1) & 1;
    }

    public int kthGrammar2(int n, int k) {
        if (n == 1) {
            return 0;
        }
        // 递归获取上一行父节点的值
        int parent = kthGrammar(n - 1, (k + 1) / 2);
        // k 为奇数保持不变，为偶数则异或 1 取反
        return (k & 1) == 1 ? parent : (parent ^ 1);
    }



    /**
     * 775. 全局倒置与局部倒置
     * 1、局部倒置一定是全局倒置：因为相邻下标 (i, i + 1) 本身就满足 i 小于 i + 1。
     * 2、等价转化：全局倒置数量等于局部倒置数量，当且仅当数组中不存在任何“非局部倒置”——即不存在下标距离大于等于 2 的逆序对（j >= i + 2 且 nums[i] > nums[j]）。
     * 只需维护前缀最大值 maxPrefix（记录 0 到 i 的最大值），检查它是否大于 nums[i + 2] 即可：
     * @param nums nums
     * @return ans
     */
    public boolean isIdealPermutation(int[] nums) {
        int maxPrefix = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            maxPrefix = Math.max(maxPrefix, nums[i]);
            if (maxPrefix > nums[i + 2]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 769. 最多能完成排序的块
     * 因为数组 arr 是 [0, n - 1] 的一个排列（没有重复数字，且最小值是 0），所以整个数组排好序后，下标 i 位置上放的数字必定是 i。
     * @param arr arr
     * @return ans
     */
    public int maxChunksToSorted(int[] arr) {
        int ans = 0;
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
            // 前 i 个元素的最大值恰好等于下标 i，说明 [0..i] 已经凑齐
            if (max == i) {
                ans++;
            }
        }
        return ans;
    }

    /**
     * 762. 二进制表示中质数个计算置位
     * @param left l
     * @param right r
     * @return ans
     */
    public int countPrimeSetBits1(int left, int right) {
        Set<Integer> set = new HashSet<>(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31));
        int cnt = 0;
        for (int i = left; i <= right; i++) {
            int bitCount = Integer.bitCount(i);
            if (set.contains(bitCount)) {cnt++;}
        }
        return cnt;
    }

    public int countPrimeSetBits(int left, int right) {
        final int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31};
        int ans = 0;
        for (int p : primes) {
            ans += countWithKBits(right, p) - countWithKBits(left - 1, p);
        }
        return ans;
    }

    // 统计 [1, x] 中二进制恰好包含 k 个 1 的整数个数
    private int countWithKBits(int x, int k) {
        int count = 0;
        for (int i = 30; i >= 0 && k >= 0; i--) {
            if ((x & (1 << i)) != 0) {
                // 当前位填 0，低 i 位任选 k 个位置填 1
                count += comb(i, k);
                // 当前位固定填 1，剩余需要填的 1 减一
                k--;
            }
        }
        // 如果循环结束 k 恰好减为 0，说明 x 本身也满足条件
        if (k == 0) {
            count++;
        }
        return count;
    }

    private int comb(int n, int k) {
        if (k < 0 || k > n) return 0;
        if (k == 0 || k == n) return 1;
        k = Math.min(k, n - k);
        long res = 1;
        for (int i = 1; i <= k; i++) {
            res = res * (n - i + 1) / i;
        }
        return (int) res;
    }


    /*
     * 756. 金字塔转换矩阵
     * @param bottom bottom
     * @param allowed allowed
     * @return ans
     */
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        // trans[i][j] 用位掩码记录底座为 (i, j) 时，顶部允许放置哪些字母（0~5 对应 'A'~'F'）,替换Map<String, List<Character>>，例如 "BC" -> ['C']
        final int[][] trans = new int[6][6];
        // 记录已经验证过无法到达塔尖的层状态，避免重复搜索
        final Set<String> failed = new HashSet<>();
        for (String s : allowed) {
            int left = s.charAt(0) - 'A';
            int right = s.charAt(1) - 'A';
            int top = s.charAt(2) - 'A';
            trans[left][right] |= (1 << top);
        }
        return buildNextLayer(bottom, new char[bottom.length() - 1], 0, trans, failed);
    }

    /**
     * @param cur   当前层的字符串
     * @param next  正在构建的上一层字符数组
     * @param index 当前正在填充 next 的第 index 个位置
     */
    private boolean buildNextLayer(String cur, char[] next, int index, int[][] trans, Set<String> failed) {
        // 当前层长度为 1，说明已成功搭到塔尖
        if (cur.length() == 1) {
            return true;
        }
        // 准备构建新的一层前，若该层状态已失败过则直接剪枝
        if (index == 0 && failed.contains(cur)) {
            return false;
        }
        // 当前的 next 层已全部填满，继续递归向上构建
        if (index == cur.length() - 1) {
            String nextStr = new String(next);
            if (buildNextLayer(nextStr, new char[nextStr.length() - 1], 0, trans, failed)) {
                return true;
            }
            failed.add(nextStr);
            return false;
        }

        // 遍历所有允许放在 (cur[index], cur[index + 1]) 之上的字母
        int left = cur.charAt(index) - 'A';
        int right = cur.charAt(index + 1) - 'A';
        int mask = trans[left][right];

        for (int c = 0; c < 6; c++) {
            if ((mask & (1 << c)) != 0) {
                next[index] = (char) ('A' + c);
                if (buildNextLayer(cur, next, index + 1, trans, failed)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 754. 到达终点数字
     * @param target target
     * @return ans
     */
    public int reachNumber(int target) {
        target = Math.abs(target);
        int k = 0;
        while (target > 0) {
            k++;
            target -= k;
        }
        return target % 2 == 0 ? k : k + 1 + k % 2;
    }

    /**
     * 747. 至少是其他数字两倍的最大数
     * @param nums nums
     * @return ans
     */
    public int dominantIndex(int[] nums) {
        int first = 0, second = -1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[first]) {
                second = first;
                first = i;
            } else if (second == -1 || nums[i] > nums[second]) {
                second = i;
            }
        }
        return nums[first] >= 2 * nums[second] ? first : -1;
    }

    /**
     * 746. 使用最小花费爬楼梯
     * @param cost cost
     * @return ans
     */
    public int minCostClimbingStairs(int[] cost) {
        int a = 0, b = 0;
        for (int i = 2; i <= cost.length; i++) {
            int c = Math.min(a + cost[i - 2], b + cost[i - 1]) ;
            a = b;
            b = c;
        }
        return b;
    }


    /**
     * 740. 删除并获得点数
     * 令 dp[i] 表示数值在 [0, i]范围内能获得的最大点数
     * 不选 i：收益为 dp[i - 1]选择 i：收益为 dp[i - 2] + sum[i]
     * 计算 dp[i] 只依赖 dp[i-1] 和 dp[i-2]，可以用两个变量维护状态，将空间复杂度降为 O(1)
     * @param nums nums
     * @return ans
     */
    public int deleteAndEarn(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        // 找最大值确定桶的大小
        int maxVal = 0;
        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
        }
        // 统计每个数值的总点数贡献
        int[] sum = new int[maxVal + 1];
        for (int num : nums) {
            sum[num] += num;
        }
        // 滚动变量优化空间复杂度为 O(1)
        int first = 0;
        int second = sum[0];
        for (int i = 1; i <= maxVal; i++) {
            int temp = Math.max(second, first + sum[i]);
            first = second;
            second = temp;
        }
        return second;
    }

    /**
     * 738. 单调递增的数字
     * @param n n
     * @return ans
     */
    public int monotoneIncreasingDigits(int n) {
        char[] chars = String.valueOf(n).toCharArray();
        int flag = chars.length; // 记录从哪个索引开始全变为 '9'
        // 从右往左遍历比较相邻字符
        for (int i = chars.length - 1; i > 0; i--) {
            if (chars[i - 1] > chars[i]) {
                chars[i - 1]--;
                flag = i;
            }
        }
        // 将 flag 及其之后的位置全部置为 '9'
        for (int i = flag; i < chars.length; i++) {
            chars[i] = '9';
        }
        return Integer.parseInt(new String(chars));
    }

    /**
     * 735. 小行星碰撞
     * @param asteroids as
     * @return ans
     */
    public int[] asteroidCollision(int[] asteroids) {
        LinkedList<Integer> stack = new LinkedList<>();
        for (int i = 0; i < asteroids.length; i++) {
            int asteroid = asteroids[i];
            if (asteroid > 0 || stack.isEmpty()) stack.push(asteroid);
            else if (stack.peek() < 0 ) stack.push(asteroid);
            else if (stack.peek() <= -asteroid) {
                if (stack.pop() < -asteroid) {
                    i--;
                }
            }
        }
        int[] ans = new int[stack.size()];
        for (int i = stack.size() - 1; i >= 0; i--) {
            ans[i] = stack.pop();
        }
        return ans;
    }

    /**
     * 724. 寻找数组的中心下标
     * @param nums nums
     * @return ans
     */
    public int pivotIndex(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int ans = -1;
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (leftSum == sum - leftSum - nums[i]) {
                ans = i;
                break;
            }
            leftSum += nums[i];
        }
        return ans;
    }

    /**
     * 714. 买卖股票的最佳时机含手续费
     * 第一种 dp 方法， 第二种是 贪心
     *
     * @param prices prices
     * @param fee fee
     * @return ans
     */
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        // 定义状态 dp[i][0] 表示第 i 天交易完后手里没有股票的最大利润，dp[i][1] 表示第 i 天交易完后手里持有一支股票的最大利润（i 从 0 开始）
        // 注意到dp[i][0] 和 dp[i][1] 只会从 dp[i−1][0] 和 dp[i−1][1] 转移而来
        // 因此使用两个变量 sell 以及 buy 分别表示 dp[..][0] 和 dp[..][1] 直接进行状态转移即可。
        int sell = 0, buy = -prices[0];
        for (int i = 1; i < n; ++i) {
            // 前一天已经没有股票，即 dp[i−1][0] 或 前一天结束的时候手里持有一支股票，即 dp[i−1][1]
            sell = Math.max(sell, buy + prices[i] - fee);
            // 前一天已经持有一支股票，即 dp[i−1][1] 或 前一天结束时还没有股票且要买入，即 dp[i−1][0] − prices[i]
            buy = Math.max(buy, sell - prices[i]);
        }
        return sell;
    }

    public int maxProfit2(int[] prices, int fee) {
        int n = prices.length;
        // 我们换一个角度考虑，将手续费放在买入时进行计算
        int buy = prices[0] + fee;
        int profit = 0;
        for (int i = 1; i < n; ++i) {
            if (prices[i] + fee < buy) {
                // 当前的股票价格 prices[i] 加上手续费 fee 小于 buy，我们将 buy 更新为 prices[i]+fee
                buy = prices[i] + fee;
            } else if (prices[i] > buy) {
                // 如果当前的股票价格 prices[i] 大于 buy，那么我们直接卖出股票并且获得 prices[i]−buy 的收益
                profit += prices[i] - buy;
                // 此时卖出股票可能并不是全局最优，可以提供一个反悔操作，看成当前手上拥有一支买入价格为 prices[i] 的股票，将 buy 更新为 prices[i]
                // 如果下一天股票价格继续上升，我们会获得 prices[i+1]−prices[i] 的收益，加上这一天 prices[i]−buy 的收益
                // 恰好就等于在这一天不进行任何操作，而在下一天卖出股票的收益
                buy = prices[i];
            }
        }
        return profit;
    }




    /**
     * 712. 两个字符串的最小ASCII删除和
     * @param s1 s1
     * @param s2 s2
     * @return ans
     */
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        // dp[i][j] 表示使 s1[0...i-1] 和 s2[0...j-1] 相等所需的最小 ASCII 删除和
        int[][] dp = new int[m + 1][n + 1];

        // 初始化边界条件
        // 当 s2 为空串时，只能删光 s1 的前 i 个字符
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] + s1.charAt(i - 1);
        }
        // 当 s1 为空串时，只能删光 s2 的前 j 个字符
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] + s2.charAt(j - 1);
        }

        // 状态转移
        for (int i = 1; i <= m; i++) {
            char c1 = s1.charAt(i - 1);
            for (int j = 1; j <= n; j++) {
                char c2 = s2.charAt(j - 1);

                if (c1 == c2) {
                    // 字符匹配，无需删除
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 字符不匹配，取删除 s1[i-1] 或删除 s2[j-1] 的较小代价
                    dp[i][j] = Math.min(
                            dp[i - 1][j] + c1,
                            dp[i][j - 1] + c2
                    );
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 698. 划分为k个相等的子集
     * 1. 数据规模信号：注意条件 N <= 16，这是极强烈的指数级复杂度信号，排除普通贪心/线性DP，锁定【回溯搜索 (DFS)】。
     * 2. 为什么贪心会错：本题本质是 NP-Hard 的装箱问题，局部最优解（如顺序摆放）会打乱全局组合，无法保证得出可行解。
     * 3. 决策模型构建：站在“数字”的角度，按顺序将 nums[index] 尝试放入 k 个桶中的某一个（状态树分支为 k^N）。
     * 【三大核心剪枝策略】
     * - 剪枝 1（可行性）：总和不能整除 k 或最大元素 > target 时，直接返回 false。
     * - 剪枝 2（先大后小/降序）：优先放置大数。大数占空间大，若放不下会极早触发越界返回，大幅削减搜索树深度。
     * - 剪枝 3（桶去重/对称性）：若 buckets[i] == buckets[i-1]，说明前一个同状态的桶放入该数后已验证失败，
     *   当前桶放入也必然失败，直接 continue 跳过。
     * @param nums nums
     * @param k k
     * @return ans
     */
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % k != 0) return false;

        int target = sum / k;

        // 排序并降序处理
        Arrays.sort(nums);
        int n = nums.length;
        if (nums[n - 1] > target) return false;

        // 建立 k 个桶，记录各桶当前累加和
        int[] buckets = new int[k];

        // 从最大的数字开始回溯放桶
        return canPartitionKSubsetsBacktrack(nums, n - 1, buckets, target);
    }

    /**
     * 回溯搜索核心逻辑：将 nums[index] 尝试放入 k 个桶中的某一个
     *
     * @param nums    排序后的输入数组
     * @param index   当前处理的数字下标（从 n-1 到 0 降序）
     * @param buckets 存储当前 k 个桶累加和的数组
     * @param target  每个桶的目标和
     * @return 当前分支能否找到可行解
     */
    private boolean canPartitionKSubsetsBacktrack(int[] nums, int index, int[] buckets, int target) {
        // 所有数字安排完毕，说明分割成功
        if (index < 0) return true;

        for (int i = 0; i < buckets.length; i++) {
            // 剪枝 1：如果放到该桶后超限，跳过
            if (buckets[i] + nums[index] > target) {
                continue;
            }

            // 剪枝 2：如果当前桶的状态与前一个桶相同，跳过以避免重复搜索
            if (i > 0 && buckets[i] == buckets[i - 1]) {
                continue;
            }

            // 做选择
            buckets[i] += nums[index];

            // 递归下一个数字
            if (canPartitionKSubsetsBacktrack(nums, index - 1, buckets, target)) {
                return true;
            }

            // 撤销选择（回溯）
            buckets[i] -= nums[index];
        }
        return false;
    }

    /**
     *  697. 数组的度
     * @param nums nums
     * @return ans
     */
    public int findShortestSubArray(int[] nums) {
        // key: 元素值, value: int[3]{频次, 第一次出现的位置, 最后一次出现的位置}
        Map<Integer, int[]> map = new HashMap<>();
        int maxDegree = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (!map.containsKey(num)) {
                map.put(num, new int[]{1, i, i});
            } else {
                int[] info = map.get(num);
                info[0]++;   // 频次 +1
                info[2] = i; // 更新最后出现的位置
            }
            // 动态记录最大度
            maxDegree = Math.max(maxDegree, map.get(num)[0]);
        }

        int minLen = nums.length;
        // 遍历哈希表，找出所有达到最大度的元素，计算最小子数组长度
        for (int[] info : map.values()) {
            if (info[0] == maxDegree) {
                minLen = Math.min(minLen, info[2] - info[1] + 1);
            }
        }
        return minLen;
    }


    public int findShortestSubArray2(int[] nums) {
        int maxNum = 0; //计算需要的数组大小maxNum
        for (int num : nums) {
            if (num > maxNum) maxNum = num;
        }
        // 由于题目限定 nums[i] 的范围通常较小（LeetCode 697 题中 0 <= nums[i] < 50000），用固定大小数组代替 HashMap
        int[] count = new int[maxNum + 1];
        int[] first = new int[maxNum + 1];
        int[] last = new int[maxNum + 1];
        // 计算度
        int maxDegree = 0;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (count[num] == 0) {
                first[num] = i; // 开始位置
            }
            count[num]++; // 频次 +1
            last[num] = i; // 更新最后出现的位置
            // 动态记录最大度
            if (count[num] > maxDegree) {
                maxDegree = count[num];
            }
        }
        int minLen = nums.length;
        // 遍历数组，找出所有达到最大度的元素，计算最小子数组长度
        for (int num : nums) {
            if (count[num] == maxDegree) {
                minLen = Math.min(minLen, last[num] - first[num] + 1);
            }
        }
        return minLen;
    }



    /**
     * 696. 计数二进制子串
     * @param s s
     * @return ans
     */
    public int countBinarySubstrings(String s) {
        char[] ca = s.toCharArray();
        int ans = 0;
        int last = 0;
        int cur = 1;

        for (int i = 1; i < ca.length; i++) {
            if (ca[i] == ca[i - 1]) {
                cur++;
            } else {
                ans += Math.min(last, cur);
                last = cur;
                cur = 1;
            }
        }
        ans += Math.min(last, cur);

        return ans;
    }

    /**
     * 693. 交替位二进制数
     * @param n n
     * @return ans
     */
    public boolean hasAlternatingBits(int n) {
        // 1. 错位相异或,这样就会得到最高位之后全是1的数
        int temp = n ^ (n >> 1);
        // 2. 检查 temp 是否为全 1 的二进制数（如 111...1）， +1就会进位，最高位后续全是0，&就是得到0
        return (temp & (temp + 1)) == 0;
    }

    public boolean hasAlternatingBits2(int n) {
        while (n > 0) {
            if (((n>>1)&1) == (n & 1)) return false;
            n >>= 1;
        }
        return true;
    }

    /**
     * 682. 棒球比赛
     * 用原生数组模拟栈 + 入栈求和
     * @param operations 1
     * @return ans
     */
    public int calPoints(String[] operations) {
        int[] scores = new int[operations.length];
        int size = 0;
        int sum = 0;

        for (String op : operations) {
            switch (op) {
                case "+":
                    scores[size] = scores[size - 1] + scores[size - 2];
                    sum += scores[size];
                    size++;
                    break;
                case "D":
                    scores[size] = scores[size - 1] * 2;
                    sum += scores[size];
                    size++;
                    break;
                case "C":
                    sum -= scores[size - 1];
                    size--;
                    break;
                default:
                    int score = Integer.parseInt(op);
                    scores[size] = score;
                    sum += score;
                    size++;
                    break;
            }
        }

        return sum;
    }

    /**
     * 673. 最长递增子序列的个数
     * @param nums nums
     * @return ans
     */
    public int findNumberOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        int[] dp = new int[n];
        int[] count = new int[n];

        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            // 初始每个元素自身构成长度为 1 的子序列，计数为 1
            count[i] = 1;

            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        // 找到更长的子序列，重置并继承 count[j]
                        count[i] = count[j];
                    } else if (dp[j] + 1 == dp[i]) {
                        // 找到相同长度的子序列，累加 count[j]
                        count[i] += count[j];
                    }
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] == maxLen) {
                ans += count[i];
            }
        }
        return ans;
    }

    /**
     * 670. 最大交换
     * @param num num
     * @return ans
     */
    public int maximumSwap(int num) {
        char[] charArray = String.valueOf(num).toCharArray();
        int n = charArray.length;

        // 1. 记录数字 0-9 最后一次出现的索引
        int[] last = new int[10];
        for (int i = 0; i < n; i++) {
            last[charArray[i] - '0'] = i;
        }

        // 2. 从左到右扫描，寻找最佳交换点
        for (int i = 0; i < n; i++) {
            // 从 9 往下找到当前字符的最大替换可能
            for (int d = 9; d > charArray[i] - '0'; d--) {
                if (last[d] > i) {
                    // 交换位置 i 和 last[d]
                    char temp = charArray[i];
                    charArray[i] = charArray[last[d]];
                    charArray[last[d]] = temp;

                    // 交换一次后即为最大值，直接返回
                    return Integer.parseInt(new String(charArray));
                }
            }
        }

        // 若无需交换，返回原值
        return num;
    }


    /**
     * 667. 优美的排列 II
     * @param n n
     * @param k k
     * @return ans
     */
    public int[] constructArray(int n, int k) {
        int[] ans = new int[n];
        int l = 1, r = k + 1;
        for (int i = 0; i < k+1; i++) {
            ans[i] = (i & 1) == 0 ? l++ : r--;
        }
        for (int i = k+2; i <= n; i++) {
            ans[i-1] = i;
        }
        return ans;
    }

    /**
     * 665. 非递减数列
     * @param nums nums
     * @return ans
     */
    public boolean checkPossibility(int[] nums) {
        if (nums.length < 3) return true;
        boolean charge = false;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] <= nums[i+1]) continue;
            if (charge) return false;
            charge = true;
            if (i == 0 || nums[i-1] <= nums[i+1]) {
                nums[i] = nums[i+1];
            } else nums[i + 1] = nums[i];
        }
        return true;
    }

    /**
     * 659. 分割数组为连续子序列
     * @param nums 按非递减顺序排列的数组
     * @return ans
     */
    public boolean isPossible(int[] nums) {
        if (nums.length == 0) return false;

        // frequency 记录尚未分配的数字数量；tails 记录以某个数字结尾的子序列数量。
        Map<Integer, Integer> frequency = new HashMap<>();
        Map<Integer, Integer> tails = new HashMap<>();
        for (int num : nums) {
            frequency.merge(num, 1, Integer::sum);
        }

        for (int num : nums) {
            int remaining = frequency.getOrDefault(num, 0);
            if (remaining == 0) continue;
            frequency.put(num, remaining - 1);

            // 优先延长已有序列，避免留下无法达到长度 3 的短序列。
            int extendable = tails.getOrDefault(num - 1, 0);
            if (extendable > 0) {
                tails.put(num - 1, extendable - 1);
                tails.merge(num, 1, Integer::sum);
            } else if (frequency.getOrDefault(num + 1, 0) > 0
                    && frequency.getOrDefault(num + 2, 0) > 0) {
                // 无法延长时，必须同时取到后两个连续数字，才能新建合法序列。
                frequency.put(num + 1, frequency.get(num + 1) - 1);
                frequency.put(num + 2, frequency.get(num + 2) - 1);
                // 新建的序列以 num + 2 结尾。
                tails.merge(num + 2, 1, Integer::sum);
            } else {
                return false;
            }
        }
        return true;
    }

    /**
     * 658. 找到 K 个最接近的元素
     * 由于原数组 arr 已经是有序的，寻找 $k$ 个最接近 $x$ 的元素，等价于在数组中寻找一个长度为 $k$ 的连续子数组 $[l, r]$
     * 这个逻辑的本质是：比较“舍弃 $arr[mid]$”和“纳入 $arr[mid + k]$”哪一个更优。
     * 对比窗口 $A$ 和窗口 $B$，它们共同包含了中间的 $k - 1$ 个元素（即 $arr[mid + 1]$ 到 $arr[mid + k - 1]$）。
     * @param arr arr
     * @param k k
     * @param x x
     * @return ans
     */
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l = 0, r = arr.length - k;

        // 二分查找区间 [0, arr.length - k]
        while (l < r) {
            int mid = l + (r - l) / 2;
            // 比较窗口左端点外侧和右端点的距离
            if (x - arr[mid] > arr[mid + k] - x) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        // 构造结果集，预设初始容量避免扩容
        List<Integer> ans = new ArrayList<>(k);
        for (int i = l; i < l + k; i++) {
            ans.add(arr[i]);
        }
        return ans;

    }

    /**
     * 647. 回文子串
     * @param s s
     * @return ans
     */
    public int countSubstrings(String s) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // 以 s[i] 为中心扩展（奇数长度）
            count += countSubstringsExtend(s, i, i, n);
            // 以 s[i] 和 s[i+1] 为中心扩展（偶数长度）
            count += countSubstringsExtend(s, i, i + 1, n);
        }

        return count;
    }

    private int countSubstringsExtend(String s, int left, int right, int n) {
        int res = 0;
        // 向两边扩展，只要满足回文条件就计数 +1
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            res++;
            left--;
            right++;
        }
        return res;
    }

    /**
     * 646. 最长数对链
     * @param pairs pairs
     * @return ans
     */
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[1]));
        int ans = 1;
        int right = pairs[0][1];
        for (int[] pair : pairs ) {
            if (right < pair[0]) {
                right = pair[1];
                ans++;
            }
        }
        return ans;
    }

    /**
     * 643. 子数组最大平均数 I
     * @param nums nums
     * @param k k
     * @return ans
     */
    public double findMaxAverage(int[] nums, int k) {
        long sum = 0, max = 0;
        for(int i = 0; i < k; i++) {
            sum += nums[i];
        }
        max = sum;
        for (int i = k; i < nums.length;  i++) {
            sum += (nums[i] - nums[i - k]);
            max = Math.max(max, sum);
        }
        return max * 1.0  /k ;
    }

    /**
     * 640. 求解方程
     * @param equation equation
     * @return ans
     */
    public String solveEquation(String equation) {
        int factor = 0, val = 0;
        int index = 0, n = equation.length(), sign1 = 1; // 等式左边默认系数为正
        while (index < n) {
            if (equation.charAt(index) == '=') {
                sign1 = -1; // 等式右边默认系数为负
                index++;
                continue;
            }

            int sign2 = sign1, number = 0;
            // 记录 number 是否有效
            boolean valid = false;
            // 去掉前面的符号
            if (equation.charAt(index) == '-' || equation.charAt(index) == '+') {
                sign2 = (equation.charAt(index) == '-') ? -sign1 : sign1;
                index++;
            }
            while (index < n && Character.isDigit(equation.charAt(index))) {
                number = number * 10 + (equation.charAt(index) - '0');
                index++;
                valid = true;
            }

            if (index < n && equation.charAt(index) == 'x') { // 变量
                factor += valid ? sign2 * number : sign2;
                index++;
            } else { // 数值
                val += sign2 * number;
            }
        }

        if (factor == 0) {
            return val == 0 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (-val / factor);
    }

    /**
     * 638. 大礼包
     * @param price price
     * @param special special
     * @param needs needs
     * @return ans
     */
    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        int n = price.size();

        // 过滤不需要计算的大礼包，只保留需要计算的大礼包
        List<List<Integer>> filterSpecial = new ArrayList<>();
        for (List<Integer> sp : special) {
            int totalCount = 0, totalPrice = 0;
            for (int i = 0; i < n; ++i) {
                totalCount += sp.get(i);
                totalPrice += sp.get(i) * price.get(i);
            }
            if (totalCount > 0 && totalPrice > sp.get(n)) {
                filterSpecial.add(sp);
            }
        }
        Map<List<Integer>, Integer> memo = new HashMap<>();
        return shoppingOffersDfs(price, needs, filterSpecial, n, memo);
    }

    // 记忆化搜索计算满足购物清单所需花费的最低价格
    private int shoppingOffersDfs(List<Integer> price, List<Integer> curNeeds, List<List<Integer>> filterSpecial, int n,
                                 Map<List<Integer>, Integer> memo) {
        if (!memo.containsKey(curNeeds)) {
            int minPrice = 0;
            // 不购买任何大礼包，原价购买购物清单中的所有物品
            for (int i = 0; i < n; ++i) {
                minPrice += curNeeds.get(i) * price.get(i);
            }
            for (List<Integer> curSpecial : filterSpecial) {
                int specialPrice = curSpecial.get(n);
                List<Integer> nxtNeeds = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    // 不能购买超出购物清单指定数量的物品
                    if (curSpecial.get(i) > curNeeds.get(i)) {
                        break;
                    }
                    nxtNeeds.add(curNeeds.get(i) - curSpecial.get(i));
                }
                // 大礼包可以购买, 没有触发break
                if (nxtNeeds.size() == n) {
                    minPrice = Math.min(minPrice,
                            shoppingOffersDfs(price, nxtNeeds, filterSpecial, n, memo) + specialPrice);
                }
            }
            memo.put(curNeeds, minPrice);
        }
        return memo.get(curNeeds);
    }




    /**
     * 633. 平方数之和
     * @param c c
     * @return ans
     */
    public boolean judgeSquareSum(int c) {
        if (c == 0) return true;
        int start = (int) Math.sqrt(c);
        for (int i = start; i >= 0; i--) {
            int re = c - i * i;
            int t = (int) Math.sqrt(re);
            if (t * t == re) return true;
            // 这样之前已经计算过了，不需要重复计算
            if (re > i * i) break;
        }
        return false;
    }

    /**
     * 628. 三个数的最大乘积
     * 其实就是找到最大的3个数，或者 最小的2个数和最大的数 ，看下哪个乘积最大
     * 使用排序最容易，也可以直击一次扫描直到这个几个值，这样解法最优
     * @param nums nums
     * @return ans
     */
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length;
        return Math.max(nums[len -1] * nums[len -2] * nums[len-3], nums[0] * nums[1] * nums[len-1]);
    }

    /**
     * 624. 数组列表中的最大距离
     * 核心逻辑:在遍历的过程中，用当前数组的极值去跟“历史极值”计算最大距离，计算完后再更新历史极值。
     * 先计算距离：
     * 用当前数组 i 的最大值减去前 0 ~ i-1 个数组中的全局最小值；
     * 用前 0 ~ i-1 个数组中的全局最大值减去当前数组 i 的最小值。
     * 此时参与计算的两个值，必然来自不同的数组（一个是之前的全局极值，一个是当前数组 i 的极值）。
     * @param arrays arrays
     * @return ans
     */
    public int maxDistance(List<List<Integer>> arrays) {
        int res = 0;
        int n;
        int min_val = arrays.get(0).get(0);
        int max_val = arrays.get(0).get(arrays.get(0).size() - 1);
        for (int i = 1; i < arrays.size(); i++) {
            n = arrays.get(i).size();
            res = Math.max(res, Math.max(Math.abs(arrays.get(i).get(n - 1) - min_val),
                    Math.abs(max_val - arrays.get(i).get(0))));
            min_val = Math.min(min_val, arrays.get(i).get(0));
            max_val = Math.max(max_val, arrays.get(i).get(n - 1));
        }
        return res;
    }

    /**
     * 624. 数组列表中的最大距离
     *  自己写的方法，如果最大和最小值是在同一个数组，那么久找其他的最小和最大值，然后对比差值，可能需要遍历2次
     * @param arrays a
     * @return ans
     */
    public int maxDistance2(List<List<Integer>> arrays) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, minIdx = 0, maxIdx = 0;
        for (int i = 0; i < arrays.size(); i++) {
            if (arrays.get(i).get(0) < min) {min = arrays.get(i).get(0); minIdx = i; }
            if (arrays.get(i).get(arrays.get(i).size() - 1) > max) {max = arrays.get(i).get(arrays.get(i).size() - 1); maxIdx = i; }
        }
        int min2 = Integer.MAX_VALUE, max2 = Integer.MIN_VALUE;
        if (minIdx == maxIdx) {
            for (int i = 0; i < arrays.size(); i++) {
                if (i != minIdx && arrays.get(i).get(0) < min2) {min2 = arrays.get(i).get(0);  }
                if (i != maxIdx &&arrays.get(i).get(arrays.get(i).size() - 1) > max2) {max2 = arrays.get(i).get(arrays.get(i).size() - 1);}
            }
        } else {
            return max - min;
        }
        return Math.max(max - min2, max2 - min);
    }

    /**
     * 621. 任务调度器
     * 基本思路： 找到出现次数最多的任务（假设最高频率为 maxCount），将它们作为骨架分割出 maxCount - 1 个冷却组，每组包含 $n+1$ 个槽位。
     * 公式推导：基础公式为：(maxCount - 1) * (n + 1) + countMax其中 countMax 为拥有最高频率的任务种类数量。
     * 边界处理： 如果任务种类非常多，填满所有冷却槽位后还有剩余任务，则不需要任何待命时间，总时间直接等于任务总长度 tasks.length。
     * A 3 B 3 C1， n=2 的情况, 我们使用A B 排列，但是由于n， 一行必须要 3个槽位， C这些可以随意放到A，B之后， 最后一行就是放 A和B的，所以公司+countMax
     * A B C
     * A B 1
     * A B
     *但是也能 n 本来就比较少 , 每次 A， B A B C 能排完，不需要分组，这个数量刚好是任务的数量，这个数量会比分组的大，司所以去max
     * @param tasks tasks
     * @param n n
     * @return ans
     */
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char c : tasks) {
            count[c - 'A']++;
        }

        // 找出最高频次
        int maxCount = 0;
        for (int c : count) {
            maxCount = Math.max(maxCount, c);
        }

        // 统计有多少个任务达到了最高频次
        int countMax = 0;
        for (int c : count) {
            if (c == maxCount) {
                countMax++;
            }
        }

        // 计算公式结果并与任务总数取最大值
        return Math.max((maxCount - 1) * (n + 1) + countMax, tasks.length);
    }

    /**
     * 611. 有效三角形的个数
     * @param nums nums
     * @return ans
     */
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int ans = 0, len = nums.length;
        // 从大到小固定最长边 nums[i]
        for (int i = len - 1; i >= 2; i--) {
            int left = 0, right = i - 1;

            while (left < right) {
                if (nums[left] + nums[right] > nums[i]) {
                    // nums[left] + nums[right] > nums[i]
                    // 则 nums[left+1] .. nums[right-1] 加上 nums[right] 也必定大于 nums[i]
                    ans += right - left;
                    // 缩小右界，继续寻找
                    right--;
                } else {
                    // 两数之和太小，增大左界
                    left++;
                }
            }
        }
        return ans;
    }

    /**
     * 605. 种花问题
     * @param flowerbed flowerbed
     * @param n n
     * @return ans
     */
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int pre = 0;
        for (int i = 0; i < flowerbed.length - 1 && n > 0; i++) {
            if (flowerbed[i] == 1) {pre = 1; continue;}
            if (pre == 1 ) {pre = 0; continue;}
            if (flowerbed[i + 1] == 1) {pre =1; i++; continue;}
            n--;
            pre = 1;
        }
        if (flowerbed[flowerbed.length -1] == 0 && pre == 0) n--;
        return  n < 1;
    }

    /**
     * 600. 不含连续1的非负整数
     * @param n n
     * @return ans
     */
    public int findIntegers(int n) {
        // 1. 预处理 dp 数组，dp[i] 表示长度为 i 的二进制字符串中无连续 1 的合法方案数
        // * 如果最高位填 0，则剩下 i-1 位可以任意合法填报，方案数为 dp[i-1]
        // * 如果最高位填 1，为避免连续 1，次高位必须填 0，剩下 i-2 位可以任意合法填报，方案数为 dp[i-2]
        int[] dp = new int[31];
        dp[0] = 1;
        dp[1] = 2;
        for (int i = 2; i < 31; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        int res = 0;
        int preBit = 0; // 记录前一位的二进制值

        // 2. 从最高位（第 29 位，因为 10^9 < 2^30）向低位遍历
        for (int i = 29; i >= 0; i--) {
            int val = 1 << i;
            if ((n & val) != 0) {
                // 当前位i是 1 (i是从0算的，所以后续不是累加dp[i+1])
                // 如果我们假设填0，累加把当前位填 0 时的合法方案数dp[i]
                // 随后，我们保留这一位填 1 的状态，继续考察更低位。
                res += dp[i];
                // 如果出现连续的 1，说明后面的路径均非法，提前结束遍历(因为我们默认这位填1了，如果前面一位也填1那就会导致后续的所有结果都不对)
                if (preBit == 1) {
                    break;
                }
                preBit = 1;
            } else {
                preBit = 0;
            }

            // 如果成功遍历到最后一位且无连续 1，说明 n 本身也是合法的，答案 +1
            if (i == 0) {
                res += 1;
            }
        }
        return res;
    }

    /**
     * 598. 区间加法 II
     * @param m m
     * @param n n
     * @param ops ops
     * @return ans
     */
    public int maxCount(int m, int n, int[][] ops) {
        if (ops.length == 0) return m *n;
        for (int[] op : ops) {
            ops[0][0] = Math.min( ops[0][0], op[0]);
            ops[0][1] = Math.min( ops[0][1], op[1]);
        }
        return  ops[0][0]* ops[0][1];
    }


    /**
     * 594. 最长和谐子序列
     * @param nums nums
     * @return ans
     */
    public int findLHS(int[] nums) {
        if (nums.length < 2) return 0;
        Arrays.sort(nums);
        int ans = 0, left = 0, right = 1;
        while (right < nums.length) {
            if (nums[right] - nums[left] > 1) {left++; continue;}
            if (nums[right] - nums[left] == 1) {
                ans = Math.max(ans, right - left + 1);
            }
            right++;
        }
        return ans;
    }


    /**
     * 593. 有效的正方形
     * 通过排序可以得到1，4对角，2，3也也是对角。正方形各边相等，对角线相等（菱形4边也相等）
     * @param p1 p1
     * @param p2 p2
     * @param p3 p3
     * @param p4 p4
     * @return ans
     */
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        List<int[]> list = Arrays.asList(p1, p2,p3,p4);
        list.sort(Comparator.<int[]>comparingInt(v -> v[0]).thenComparing(v1->v1[1]));
        int[] a1= list.get(0), a2= list.get(1), a3= list.get(2), a4= list.get(3);
        int l1 = (a1[0] - a2[0]) * (a1[0] - a2[0]) + (a1[1] - a2[1]) * (a1[1] - a2[1]);
        int l2 = (a1[0] - a3[0]) * (a1[0] - a3[0]) + (a1[1] - a3[1]) * (a1[1] - a3[1]);
        int l3 = (a4[0] - a3[0]) * (a4[0] - a3[0]) + (a4[1] - a3[1]) * (a4[1] - a3[1]);
        int l4 = (a4[0] - a3[0]) * (a4[0] - a3[0]) + (a4[1] - a3[1]) * (a4[1] - a3[1]);
        if (l1 == 0 || l1 != l2 || l1 != l3 || l1 != l4) return false;
        int l5 = (a2[0] - a3[0]) * (a2[0] - a3[0]) + (a2[1] - a3[1]) * (a2[1] - a3[1]);
        int l6 = (a4[0] - a1[0]) * (a4[0] - a1[0]) + (a4[1] - a1[1]) * (a4[1] - a1[1]);
        return 2 * l1 == l5 && l5 == l6;
    }

    /**
     * 581. Shortest Unsorted Continuous Subarray
     * @param nums nums
     * @return ans
     */
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int maxn = Integer.MIN_VALUE, right = -1;
        int minn = Integer.MAX_VALUE, left = -1;
        for (int i = 0; i < n; i++) {
            if (maxn > nums[i]) {
                right = i;
            } else {
                maxn = nums[i];
            }
            if (minn < nums[n - i - 1]) {
                left = n - i - 1;
            } else {
                minn = nums[n - i - 1];
            }
        }
        return right == -1 ? 0 : right - left + 1;
    }


    /**
     * 575. Distribute Candies
     * @param candyType type
     * @return ans
     */
    public int distributeCandies(int[] candyType) {
        return Math.min(candyType.length/2, Arrays.stream(candyType).boxed().collect(Collectors.toSet()).size());
    }


    /**
     * 565. Array Nesting
     * @param nums nums
     * @return ans
     */
    public int arrayNesting(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < nums.length; i++) {
            int cnt = 0;
            int cur = 0;
            // 直接使用nums[i] 设置为n，表明已经访问过了，可以减少额外的vis数组开销。 使用i复制可以看下面的arrayNesting2 注释
            while (nums[i] != n) {
                int num = nums[i];
                nums[i] = n;
                i = num;
                cnt++;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    public int arrayNesting2(int[] nums) {
        int ans = 0;
        boolean[] vis = new boolean[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int cur = i;
            int cnt = 0;
            while (!vis[cur]) {
                vis[cur] = true;
                // 题解里面没有使用cur，而是使用i赋值， 原因是：所有的节点都只属于某一个独立的环，while循环后退出都会是原来的值
                // 每一个数字的入度和出度都严格为 1，这意味着整个数组会被完美分割成若干个互不相交的闭环。
                // 如果进入全新的环，那么退出 while 循环的时候 i 会回来到原来的值。
                // 例如 当 i = 0 时 0 -> 5 -> 6 -> 2 -> 0 ； i=1 时 1 -> 4 -> 1 ；i=2时， 已经访问跳过
                cur = nums[cur];
                ++cnt;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    /**
     * 561. Array Partition
     * @param nums nums
     * @return ans
     */
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0; i < nums.length; i+=2) {
          ans += nums[i];
        }
        return ans;
    }

    /**
     * 560. 和为 K 的子数组
     * @param nums nums
     * @param k k
     * @return ans
     */
    public int subarraySum(int[] nums, int k) {
        // pre[i]=pre[i−1]+nums[i]， 代表i的前缀和，因为只需要前一个前缀和，所以使用pre就能表示，不需要使用数组
        int ans = 0, pre = 0;
        Map<Integer, Integer> map = new HashMap<>();
        // 因果nums[i] == k, pre - k = 0也是符合，所以前缀0需要设置为1
        map.put(0,1);
        for (int num : nums) {
            // 找到前缀和为 pre - k 的下标数量
            ans += map.getOrDefault( (pre += num) - k, 0);
            map.merge(pre, 1, Integer::sum);
        }
        return ans;
    }


    /**
     * 554. 砖墙
     * @param wall wall
     * @return ans
     */
    public int leastBricks(List<List<Integer>> wall) {
        // 前缀和，如果两行的前缀和相同就说明垂直线在一起，求最多重复的前缀和就行
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        for (List<Integer> walli : wall) {
            int sum = 0;
            // 因为最后的垂直边不算，所以最后的值不能算
            for (int i = 0; i < walli.size() - 1; i++) {
                sum += walli.get(i);
                // 这个语句意义是 oldVale = map.get(key); map.put(key, oldValue + 1); 可以减少一次key查询
                Integer newValue = map.merge(sum, 1, Integer::sum);
                max = Math.max(max, newValue);
            }
        }
        return wall.size() - max;
    }


    /**
     * 553. 最优除法
     * 数学 ans = nums[0] / (nums[1]/nums[2]/.../nums[n-1])
     * @param nums nums
     * @return ans
     */
    public String optimalDivision(int[] nums) {
        if (nums.length == 1) return String.format("%d", nums[0]);
        if (nums.length == 2) return String.format("%d/%d", nums[0], nums[1]);
        return String.format("%d/(%s)", nums[0], Arrays.stream(nums).skip(1).mapToObj(String::valueOf).collect(Collectors.joining("/")));
    }

    /**
     * 540. 有序数组中的单一元素
     * 二分判断， 因为其中有一段可能包含了单个数，根据规律可以判断单数在哪一段
     * 如果 mid 是偶数，则比较 nums[mid] 和 nums[mid+1] 是否相等；
     * 如果 mid 是奇数，则比较 nums[mid−1] 和 nums[mid] 是否相等。
     * * 利用按位异或的性质，可以得到 mid 和相邻的数之间的如下关系，其中 ⊕ 是按位异或运算符：
     * 当 mid 是偶数时，mid+1=mid⊕1； eg: 1010 ^ 1 = 1011
     * 当 mid 是奇数时，mid−1=mid⊕1。 eg: 1011 ^ 1 = 1010
     * 其实就是翻转最后最后一位
     * 因此在二分查找的过程中，不需要判断 mid 的奇偶性，mid 和 mid⊕1 即为每次需要比较元素的两个下标。
     * @param nums nums
     * @return ans
     */
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == nums[mid ^ 1]) {
                left = mid + 1;
            } else  {
                right = mid;
            }
        }
        return nums[left];
    }

    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            // 跳过重复
            if(i != 0 && nums[i] == nums[i-1]) continue;
            int target = nums[i] + k;
            // 如果+k 已经超出最大值，就没有符合的数据了，可以跳过
            if (target > nums[nums.length - 1]) break;
            int search = Arrays.binarySearch(nums, i + 1, nums.length, target);
            if (search > 0) ans++;
        }
        return ans;
    }
    
    /**
     * 526. 优美的排列
     * 从左向右依次向目标排列中放入数
     * 用 vis 数组标记哪些数被使用过;用二维数组 match 保存每个位置的符合条件的数,当我们尝试向位置 index 放入数时，我们只需要遍历 match[index] 即可。
     * @param n n
     * @return ans
     */
    public int countArrangement(int n) {
        List<Integer>[] match = new List[n + 1];
        boolean[] vis = new boolean[n + 1];
        for (int i = 0; i <= n; i++) {
            match[i] = new ArrayList<>();
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i % j == 0 || j % i == 0) {
                    match[i].add(j);
                }
            }
        }
        countArrangementDfs(1, n, match, vis);
        return countArrangementAns;
    }
    int countArrangementAns = 0;

    public void countArrangementDfs(int index, int n, List<Integer>[] match, boolean[] vis) {
        if (index == n + 1) {
            countArrangementAns++;
            return;
        }
        for (int x : match[index]) {
            if (!vis[x]) {
                vis[x] = true;
                countArrangementDfs(index + 1, n, match, vis);
                vis[x] = false;
            }
        }
    }


    /**
     * 525. 连续数组
     * 使用map存前缀和，我们把0看作-1累加， 如果preSum[i]=preSum[j], 那么（i,j]之前的和为0，说明有相同的-1和相同的1累加
     * @param nums nums
     * @return ans
     */
    public int findMaxLength(int[] nums) {
        int ans = 1;
        Map<Integer, Integer> map = new HashMap<>();
        int counter = 0;
        map.put(counter, -1);
        for (int i = 0; i < nums.length; i++) {
            counter += nums[i] == 0 ? -1:1;
            Integer preIdx = map.get(counter);
            if (preIdx != null) {
                ans = Math.max(ans, i - preIdx);
            } else {
                map.put(counter, i);
            }
        }
        return ans;
    }

    /**
     * 523. 连续的子数组和
     * 第一个是官方解，比较难理解， 第二个是网友的解，更好理解
     * @param nums nums
     * @param k k
     * @return ans
     */
    public boolean checkSubarraySum(int[] nums, int k) {
        int m = nums.length;
        if (m < 2) {
            return false;
        }
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int remainder = 0;
        for (int i = 0; i < m; i++) {
            // 使用了前缀和思想， 最终我们只需要求余数，使用了记录余数替代sum
            // 例如 10 % 7 = 3，  (10 + n) % 7 = (3 + n) % 7 。 10和3都是一样
            remainder = (remainder + nums[i]) % k;
            Integer pre = map.get(remainder);
            if (pre != null) {
                if (i - pre >1) return true;
            } else {
                map.put(remainder, i);
            }
        }
        return false;
    }

    public boolean checkSubarraySum2(int[] nums, int k) {
        int n = nums.length;
        int[] sum = new int[n + 1];
        // 前缀和
        for (int i = 1; i <= n; i++) sum[i] = sum[i - 1] + nums[i - 1];
        Set<Integer> set = new HashSet<>();
        for (int i = 2; i <= n; i++) {
            // 这里只把n-2 的加入 ，保证查出来的都是大于1的区间
            set.add(sum[i - 2] % k);
            if (set.contains(sum[i] % k)) return true;
        }
        return false;
    }

    /**
     *   518. 零钱兑换 II
     * @param amount amount
     * @param coins coins
     * @return ans
     */
    public int change(int amount, int[] coins) {
        // dp[i] 的定义：表示凑成金额 i 的硬币组合数
        int[] dp = new int[amount + 1];
        // 金额为 0 的组合数为 1
        dp[0] = 1;
        for (int coin : coins) {
            for (int j = coin; j <= amount; j++) {
                dp[j]  += dp[j - coin];
            }
        }
        return dp[amount];
    }


    /**
     * 516. 最长回文子序列
     * 用 dp[i][j] 表示字符串 s 的下标范围 [i,j] 内的最长回文子序列的长度。
     * 假设字符串 s 的长度为 n，则只有当 0≤i≤j<n 时，才会有 dp[i][j]>0，否则 dp[i][j]=0, 并且dp[i][i]=1 。
     * @param s s
     * @return ans
     */
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n -1; i >= 0 ; i--) {
            dp[i][i] = 1;
            for (int j = i+1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) dp[i][j] = dp[i+1][j-1] + 2;
                else dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
            }
        }
        return dp[0][n -1];
    }

    /**
     * 509. 斐波那契数
     * <a href="https://leetcode.cn/problems/fibonacci-number">509. Fibonacci Number</a>
     * @param n n
     * @return ans
     */
    public int fib(int n) {
        double sqrt5 = Math.sqrt(5);
        double fibN = Math.pow((1 + sqrt5) / 2, n) - Math.pow((1 - sqrt5) / 2, n);
        return (int) Math.round(fibN / sqrt5);
    }

    public int fib2(int n) {
        if (n < 2) return n;
        int a = 0, b = 1 ;
        while (n-- > 1) {
            int t = a + b;
            a = b;
            b = t;
        }
        return b;
    }

    /**
     * 507. 完美数
     * @param num num
     * @return ans
     */
    public boolean checkPerfectNumber(int num) {
        // 答案只有几个，可以直接写出来 6,28,496,8128,33550336
        return num == 6 || num == 28 || num == 496 || num == 8128 || num == 33550336;

//        if (num < 3) return false;
//        int end = (int) Math.sqrt(num);
//        long sum = (end * end == num ? -end : 0) + 1;
//        for (int i = 2; i <= Math.sqrt(num) ; i++) {
//            int j = num / i;
//            if (i * j == num) sum += i+j;
//            if (sum > num) break;
//        }
//        return sum == num;
    }


    /**
     * 506. 相对名次
     * @param score score
     * @return ans
     */
    public String[] findRelativeRanks(int[] score) {
         String[] ans = new String[score.length];
        TreeMap<Integer, Integer> treeMap = new TreeMap<>(Comparator.reverseOrder());
        for (int i = 0; i < score.length; i++) {
            treeMap.put(score[i], i);
        }
        int i = 1;
        for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
            int idx = entry.getValue();
            if (i == 1) ans[idx] = "Gold Medal";
            else if (i == 2) ans[idx] = "Silver Medal";
            else if (i == 3) ans[idx] = "Bronze Medal";
            else ans[idx] = String.valueOf(i);
            i++;
        }
        return ans;
    }

    /**
     * 504. 七进制数
     * @param num nums
     * @return ans
     */
    public String convertToBase7(int num) {
//        return Integer.toString(num,7);
        if (num == 0) return "0";
        StringBuilder sb = new StringBuilder();
        int num1 = num > 0 ? num : -num;
        while (num1 != 0) {
            sb.append(num1 % 7);
            num1 /= 7;
        }
        if (num < 0) {sb.append("-");}
        return sb.reverse().toString();
    }

    /**
     * 503. 下一个更大元素 II
     * 这里是可以循环的，因此可以遍历的时候设置为两遍， 处理一下下表就行
     * @param nums nums
     * @return ans
     */
    public int[] nextGreaterElements(int[] nums) {
        int[] ans = new int[nums.length];
        // 默认找不到就是 -1
        Arrays.fill(ans, -1);
        Deque<Integer> stack = new LinkedList<>(); // 存索引
        for (int i = 0; i < nums.length * 2; i++) {
            int i1 = i % nums.length;
            // 单调栈查找下一个更大元素
            while (!stack.isEmpty() && nums[i1] > nums[stack.peek()]) {
                int idx = stack.pop();
                ans[idx] = nums[i1];
            }
            stack.push(i1);
        }
        return ans;
    }

    /**
     * 496. 下一个更大元素 I
     * @param nums1 nums1
     * @param nums2 nums2
     * @return ans
     */
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> ngeMap = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>(); // 存索引
        for (int i = 0; i < nums2.length; i++) {
            while (!stack.isEmpty() && nums2[i] > nums2[stack.peek()]) {
                int idx = stack.pop();
                ngeMap.put(nums2[idx], nums2[i]);
            }
            stack.push(i);
        }
        // 栈中剩余元素没有 NGE
//        while (!stack.isEmpty()) {
//            ngeMap.put(nums2[stack.pop()], -1);
//        }
        stack = null;

        int[] ans = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            ans[i] = ngeMap.getOrDefault(nums1[i], -1);
        }
        return ans;
    }

    /**
     * 495. 提莫攻击
     * @param timeSeries t
     * @param duration d
     * @return ans
     */
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int ans = duration, start = timeSeries[0];
        for (int i = 1; i < timeSeries.length; i++) {
            ans += start + duration < timeSeries[i] ? duration :timeSeries[i] - start;
            start = timeSeries[i];
        }
        return ans;
    }

    /**
     * 494. 目标和
     * 第一种是 dp， 第二种是回溯
     * @param nums nums
     * @param target target
     * @return ans
     */
    public int findTargetSumWays(int[] nums, int target) {
        // 添加 - 号的元素之和为 neg，则其余添加 + 的元素之和为 sum−neg, 得到下面公式
        // (sum−neg)−neg=sum−2⋅neg=target 这个公式可以得到 neg = (sum -taeget) / 2
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        int diff = sum - target;
        if (diff < 0 || diff % 2 != 0) {
            return 0;
        }
        int neg = diff / 2;
        //定义二维数组 dp，其中 dp[i][j] 表示在数组 nums 的前 i 个数中选取元素，使得这些元素之和等于 j 的方案数
        // 如果 j≥num，则如果不选 num，方案数是 dp[i−1][j]，如果选 num，方案数是 dp[i−1][j−num]，此时有 dp[i][j]=dp[i−1][j]+dp[i−1][j−num]
        // 由于 dp 的每一行的计算只和上一行有关，因此可以使用滚动数组的方式，去掉 dp 的第一个维度，将空间复杂度优化到 O(neg)
        int[] dp = new int[neg + 1];
        dp[0] = 1;
        for (int num : nums) {
            // 内层循环需采用倒序遍历的方式，这种方式保证转移来的是 dp[i−1][] 中的元素值
            for (int j = neg; j >= num; j--) {
                dp[j] += dp[j - num];
            }
        }
        return dp[neg];
    }

    public int findTargetSumWays2(int[] nums, int target) {
        return findTargetSumWaysDfs(nums, target, 0, 0);
    }

    private int findTargetSumWaysDfs(int[] nums, int target, int idx, int temp) {
        if (idx == nums.length)  return temp == target ? 1 : 0;
        return findTargetSumWaysDfs(nums, target, idx + 1, temp + nums[idx]) +
                findTargetSumWaysDfs(nums, target, idx + 1, temp - nums[idx]);
    }


    public int[] constructRectangle(int area) {
        int w = (int) Math.sqrt(area);
        while (area % w != 0) w--;
        return new int[]{area / w, w};
    }

    /**
     * 491. 非递减子序列
     * @param nums nums
     * @return ans
     */
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        findSubsequencesDfs(0, Integer.MIN_VALUE, nums, new ArrayList<>(), ans);
        return ans;
    }

    private void findSubsequencesDfs(int cur, int last, int[] nums, List<Integer> temp, List<List<Integer>> ans) {
        if (cur == nums.length) {
            if (temp.size() >= 2) ans.add(new ArrayList<>(temp));
            return;
        }
        if (nums[cur] >= last) {
            temp.add(nums[cur]);
            findSubsequencesDfs(cur + 1, nums[cur], nums, temp, ans);
            temp.remove(temp.size() - 1);
        }
        if (nums[cur] != last) {
            findSubsequencesDfs(cur + 1, last, nums, temp, ans);
        }
    }

    /**
     * 486. 预测赢家
     * @param nums nums
     * @return ans
     */
    public boolean predictTheWinner(int[] nums) {
        int length = nums.length;
        int[] dp = new int[length];
        System.arraycopy(nums, 0, dp, 0, length);
        for (int i = length - 2; i >= 0; i--) {
            for (int j = i + 1; j < length; j++) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[length - 1] >= 0;
    }



    /**
     * 477. 汉明距离总和
     * 重点理解 若长度为 n 的数组 nums 的所有元素二进制的第 i 位共有 c 个 1，n−c 个 0，则些元素在二进制的第 i 位上的汉明距离之和为 c⋅(n−c)
     * @param nums nums
     * @return ans
     */
    public int totalHammingDistance(int[] nums) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < 31; i++) {
            int c = 0;
            for (int num : nums) {
                c += (num >> i) & 1;
            }
            ans += c * (n -c);
        }
        return ans;
    }

    /**
     * 476. 数字的补数
     * @param num num
     * @return ans
     */
    public int findComplement(int num) {
        boolean f = true;
        for (int i = 31; i > 0 ; i--) {
            if (f && (1<<i & num) == 0) continue;
            f = false;
            num ^= 1<<i;
        }
        return num ^ 1;
    }

    /**
     * 475. 供暖器
     * @param houses h1
     * @param heaters h2
     * @return ans
     */
    public int findRadius(int[] houses, int[] heaters) {
        int max = 0;
        Arrays.sort(heaters);
        for (int house : houses) {
            // 利用java的函数， 在 heaters 中二分查找 house 的位置
//            int l = Arrays.binarySearch(heaters, houses[i]);
//            // 如果没找到，binarySearch 会返回 -(insertion point) - 1
//            if (l < 0) {
//                l = -l - 1; // 此时 l 是第一个大于 house 的供暖器索引
//            }

            // 手写查找
            int l = 0, r = heaters.length - 1;
            // 查找第一个 >= house 的 heater 索引
            while (l < r) {
                int mid = l + (r - l) / 2;
                if (heaters[mid] >= house) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            // l 就是第一个 >= house 的供暖器下标
            int dist1 = (l < heaters.length) ? Math.abs(heaters[l] - house) : Integer.MAX_VALUE;
            int dist2 = (l > 0) ? Math.abs(heaters[l - 1] - house) : Integer.MAX_VALUE;
            max = Math.max(max, Math.min(dist1, dist2));
        }
        return max;
    }

    /**
     * 474. 一和零
     * 给你一个二进制字符串数组 strs 和两个整数 m 和 n 。
     * 请你找出并返回 strs 的最大子集的长度，该子集中 最多 有 m 个 0 和 n 个 1 。
     * 如果 x 的所有元素也是 y 的元素，集合 x 是集合 y 的 子集 。
     *  两个解：
     * 第一个是优化后的
     * 第二个是官解
     * @param strs strs
     * @param m m
     * @param n n
     * @return ans
     */
    public int findMaxForm(String[] strs, int m, int n) {
        // dp[i][j] 表示最多有 i 个 0 和 j 个 1 时，能拼出的最大字符串数
        int[][] dp = new int[m + 1][n + 1];

        for (String str : strs) {
            // 统计当前字符串中 '0' 和 '1' 的个数
            int[] zerosOnes = getZerosOnes(str);
            int zeroes = zerosOnes[0], ones = zerosOnes[1];

            // 倒序遍历背包容量，防止重复使用同一个字符串
            for (int j = m; j >= zeroes; j--) {
                for (int k = n; k >= ones; k--) {
                    dp[j][k] = Math.max(dp[j][k], dp[j - zeroes][k - ones] + 1);
                }
            }
        }
        return dp[m][n];
    }

    public int findMaxForm1(String[] strs, int m, int n) {
        int length = strs.length;
        int[][][] dp = new int[length + 1][m + 1][n + 1];
        for (int i = 0; i < length; i++) {
            int[] zerosOnes = getZerosOnes(strs[i]);
            int zeros = zerosOnes[0], ones = zerosOnes[1];
            for (int j = 0; j <= m; j++) {
                for (int k = 0; k <= n; k++) {
                    if(j >= zeros && k >= ones) {
                        dp[i][j][k] = Math.max(dp[i-1][j][k], dp[i-1][j-zeros][k-ones]);
                    }
                }
            }
        }
        return dp[length][m][n];
    }


    private int[] getZerosOnes(String str) {
        int[] zerosOnes = new int[2];
        int length = str.length();
        for (int i = 0; i < length; i++) {
            zerosOnes[str.charAt(i) - '0']++;
        }
        return zerosOnes;
    }

    /**
     * 473. 火柴拼正方形
     * 你将得到一个整数数组 matchsticks ，其中 matchsticks[i] 是第 i 个火柴棒的长度。你要用 所有的火柴棍 拼成一个正方形。
     * 你 不能折断 任何一根火柴棒，但你可以把它们连在一起，而且每根火柴棒必须 使用一次 。
     * 如果你能使这个正方形，则返回 true ，否则返回 false 。
     * @param matchsticks p
     * @return ans
     */
    public boolean makesquare(int[] matchsticks) {
        if (matchsticks.length < 4) return false;
        int sum = 0, max = 0;
        for (int m : matchsticks) {
            sum += m;
            max = Math.max(max, m);
        }
        if (sum % 4 != 0) return false;
        int side = sum / 4;
        if (max > side) return false;
        // 关键优化：排序，先放大火柴，剪枝最快
        Arrays.sort(matchsticks);
        // 从最长的火柴开始递归（即数组末尾）
        return findSide(matchsticks, side, matchsticks.length - 1, new long[4]);
    }

    private boolean findSide(int[] matchsticks, long targetSide, int idx, long[] sides) {
        // 所有火柴放置完毕
        if (idx < 0) return true;
        int currentMatch = matchsticks[idx];
        for (int i = 0; i < 4; i++) {
            // 如果放入当前边超长，跳过
            if (sides[i] + currentMatch > targetSide) continue;
            // 优化 2：剪枝 - 如果当前边和上一条边长度一样，放哪条都一样，直接跳过
            if (i > 0 && sides[i] == sides[i - 1]) continue;
            // 尝试放入
            sides[i] += currentMatch;
            if (findSide(matchsticks, targetSide, idx - 1, sides)) return true;
            // 回溯
            sides[i] -= currentMatch;
        }
        return false;
    }


    /**
     * 464. 我能赢吗
     * @param maxChoosableInteger  maxChoosableInteger
     * @param desiredTotal desiredTotal
     * @return ans
     */
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if ((1 + maxChoosableInteger) * (maxChoosableInteger) / 2 < desiredTotal) {
            return false;
        }
        final Map<Integer, Boolean> memo = new HashMap<>();
        return canIWinDfs(maxChoosableInteger, 0, desiredTotal, 0, memo);
    }

    private boolean canIWinDfs(int maxChoosableInteger, int usedNumbers, int desiredTotal, int currentTotal, Map<Integer, Boolean> memo) {
        Boolean b = memo.get(usedNumbers);
        if (b != null) return b;
        boolean res = false;
        for (int i = 1; i <= maxChoosableInteger; i++) {
            if (((usedNumbers >> i) & 1) != 0) continue;
            // 情况 A：选了 i 之后直接达到或超过 desiredTotal，当前玩家直接获胜
            if (i + currentTotal >= desiredTotal) {
                res = true;
                break;
            }
            // 情况 B：选了 i 之后，轮到对手选。如果对手在接下来的状态中必败（返回 false），
            // 说明当前玩家选 i 是正确决策，当前玩家稳赢！
            if (!canIWinDfs(maxChoosableInteger, usedNumbers | (1 << i), desiredTotal, currentTotal + i, memo)) {
                res = true;
                break;
            }
        }
        memo.put(usedNumbers, res);
        return res;
    }




    /**
     * 462. 最小操作次数使数组元素相等 II
     * @param nums nums
     * @return ans
     */
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length, ret = 0, x = nums[n / 2];
        for (int num : nums) {
            ret += Math.abs(num - x);
        }
        return ret;
    }

    /**
     * 461. 汉明距离
     * 与  2220. 转换数字的最少位翻转次数  思路一样
     * @param x x
     * @param y y
     * @return ans
     */
    public int hammingDistance(int x, int y) {
        int s = x ^ y, ret = 0;
        // 调用系统函数
//        ret = Integer.bitCount(s);
        // 计算二进制1的方法
        while (s != 0) {
            s &= s - 1;
            ret++;
        }
        return ret;
    }

    /**
     * 457. 环形数组是否存在循环
     * 将确定无法形成合法环的节点设为 0，使得时间复杂度稳定降至 $O(n)$，空间复杂度维持在 $O(1)。
     * @param nums nums
     * @return ans
     */
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // 如果已经被标记为 0，说明从该点出发不可能构成合法环，直接跳过
            if (nums[i] == 0) {
                continue;
            }

            int slow = i;
            int fast = next(nums, i);

            // 保持同向的条件：确保 fast 指针走 1 步和走 2 步的节点与 slow 节点方向一致
            while (nums[slow] * nums[fast] > 0 && nums[slow] * nums[next(nums, fast)] > 0) {
                if (slow == fast) {
                    // 相遇了！检查是否是自环（长度为 1）
                    if (slow == next(nums, slow)) {
                        break; // 自环无效，跳出
                    }
                    return true; // 找到合法的环
                }

                slow = next(nums, slow);             // 慢指针走 1 步
                fast = next(nums, next(nums, fast)); // 快指针走 2 步
            }

            // 优化：如果这次探索没有成功找到合法的环，
            // 将从 i 出发且同方向的节点置为 0，避免以后重复探索
            int add = i;
            while (nums[add] * nums[next(nums, add)] > 0) {
                int tmp = add;
                add = next(nums, add);
                nums[tmp] = 0;
            }
        }

        return false;
    }

    // 辅助函数：计算当前位置向前/向后移动后的下一个下标
    private int next(int[] nums, int cur) {
        int n = nums.length;
        // (cur + nums[cur]) % n 可能为负数，加上 n 再 % n 可以确保结果落在 [0, n - 1]
        return ((cur + nums[cur]) % n + n) % n;
    }


    /**
     * 456. 132 模式
     * 给你一个整数数组 nums ，数组中共有 n 个整数。132 模式的子序列 由三个整数 nums[i]、nums[j] 和 nums[k] 组成，并同时满足：i < j < k 和 nums[i] < nums[k] < nums[j] 。
     * 如果 nums 中存在 132 模式的子序列 ，返回 true ；否则，返回 false 。
     * 这里的栈就是为了维护3的候选列表，然后2 要尽可能接近3，这样 1的选择范围才多
     * @param nums nums
     * @return ans
     */
    public boolean find132pattern(int[] nums) {
        int n = nums.length;
        if (n < 3) return false;
        // 1. 维护候选的 "3"（单调递减栈）
        Deque<Integer> stack = new LinkedList<>();
        // 2. 记录当前找到的最大 "2"（次大值），初始为负无穷
        int maxK = Integer.MIN_VALUE;
        // 3. 从 n - 2 开始倒序遍历，寻找符合条件的 "1"
        stack.push(nums[n -1]);
        for (int i = n -2; i >= 0; i--) {
            // 检查 1：当前元素能否作为 "1"？
            // 只要 nums[i] 比当前找到的最大 "2" 还小，说明已经满足 nums[i] < maxK
            // 同时 maxK 是由某个大于它的 "3" 弹出的，因此必定存在 132 模式！
            if (nums[i] < maxK) return true;
            // 检查 2：当前元素能否作为更大的 "3"？
            // 如果 nums[i] 比栈顶大，说明它可以作为更靠左、更大的 "3"
            // 此时弹出所有比 nums[i] 小的栈顶元素，这些被弹出的元素都可以退化为合法的 "2"
            while(!stack.isEmpty() && nums[i] > stack.peek()) maxK = stack.pop();
            // 检查 3：将当前元素入栈，作为后续潜在的 "3"
            // 剪枝优化：如果 nums[i] <= maxK，它就算未来被弹出，也无法把 maxK 变大，因此无须入栈
            if (nums[i] > maxK) stack.push(nums[i]);
        }
        return false;
    }


    /**
     * 455. 分发饼干
     * @param g g
     * @param s s
     * @return ans
     */
    public int findContentChildren(int[] g, int[] s) {
        if (s.length == 0) return 0;
        Arrays.sort(g);
        Arrays.sort(s);
        int g1 = 0, s1 = 0 , ans = 0 ;
        while(g1 < g.length && s1 < s.length) {
            if (s[s1] >= g[g1]) {ans++; g1++;}
             s1++;
        }
        return ans;
    }


    /**
     * 454. 四数相加 II
     * <a href="https://leetcode.cn/problems/4sum-ii/">454. 四数相加 II</a>
     * 给你四个整数数组 nums1、nums2、nums3 和 nums4 ，数组长度都是 n ，请你计算有多少个元组 (i, j, k, l) 能满足：
     * 0 <= i, j, k, l < n
     * nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0
     * @param nums1 1
     * @param nums2 2
     * @param nums3 3
     * @param nums4 4
     * @return ans
     */
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int n = nums1.length;
        int ans = 0;
        HashMap<Integer, Integer> map1 = new HashMap<>();
        for (int value : nums1) {
            for (int j = 0; j < n; j++) {
                map1.merge(-value - nums2[j], 1, Integer::sum);
            }
        }
        for (int k = 0; k < n; k++) {
            for (int l = 0; l < n; l++) {
                ans += map1.getOrDefault(nums3[k] + nums4[l], 0);
            }
        }
        return ans;
    }

    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(v -> v[1]));
        int ans = 1;
        int right = 0;
        int pos = points[0][1];
        while (right < points.length) {
            if (pos < points[right][0]) {
//                pos = Math.min(pos, points[right][1]);
//            } else {
                ans++;
                pos = points[right][1];
            }
            right++;
        }
        return ans;
    }

    /**
     * 451. 根据字符出现频率排序
     * <a href="https://leetcode.cn/problems/sort-characters-by-frequency">451. 根据字符出现频率排序</a>
     * 给定一个字符串 s ，根据字符出现的 频率 对其进行 降序排序 。一个字符出现的 频率 是它出现在字符串中的次数。
     * 返回 已排序的字符串 。如果有多个答案，返回其中任何一个。
     * @param s s
     * @return ans
     */
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.merge(s.charAt(i), 1, Integer::sum);
        }
        return map.entrySet().stream()
                .sorted(Comparator.<Map.Entry<Character, Integer>>comparingInt(Map.Entry::getValue).reversed())
                .map(v -> String.valueOf(v.getKey()).repeat(v.getValue()))
                .collect(Collectors.joining());
    }


    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        if (nums.length  == nums[nums.length -1] - nums[0]  + 1) return Collections.emptyList();
        List<Integer> ans = new ArrayList<>(nums[nums.length -1] - nums[0]  + 1 - nums.length );
        int i, r = 0;
        for (i = nums[0]; i < nums[nums.length -1]; i++) {
            if (nums[r] > i) ans.add(i);
            else r++;
        }
        return ans;
    }

    public int numberOfBoomerangs(int[][] points) {
        int ans = 0;
        for (int[] point : points) {
            Map<Integer, Integer> cnt = new HashMap<>();
            for (int[] ints : points) {
                Integer distance = (point[0] - ints[0]) * (point[0] - ints[0]) + (point[1] - ints[1]) * (point[1] - ints[1]) ;
                cnt.merge(distance, 1, Integer::sum);
            }
            for (Integer value : cnt.values()) {
                ans += value * (value -1);
            }
        }
        return ans;
    }



    public List<Integer> findDuplicates(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] !=nums[nums[i] -1]) {
                swap(nums, i, nums[i] - 1); i--;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i  + 1 != nums[i]) ans.add(nums[i]);
        }
        return ans;
    }


    public int arrangeCoins(int n) {
        int start = 1, end = 65535;
        while (start < end ) {
            int mid = (end - start + 1) / 2 + start;
            long sum = (long) mid * (1 + mid) / 2;
            if (sum <= n) start = mid;
            else end = mid - 1;
        }
        return  start;
    }





    public String addStrings2(String num1, String num2) {
        if (num1.isEmpty()) return num2;
        if (num2.isEmpty()) return num1;
        int d = 0;
        StringBuilder sb = new StringBuilder();
        int i = num1.length() - 1, j = num2.length() - 1;
        while (i >= 0 || j >= 0 ) {
            int a = i >= 0 ?  num1.charAt(i) - '0' : 0 ;
            int b = j >= 0  ? num2.charAt(j) - '0' : 0;
            d = a + b + d;
            sb.append(d % 10);
            d = d/10;
            i--;j--;
        }
        if (d > 0) sb.append(d);
        return sb.reverse().toString();
    }




    public int thirdMax(int[] nums) {
        if (nums.length == 0) return 0;
        Integer[] m = new Integer[]{null, null,null};
        for (int num : nums) {
            if (m[0] == null || num > m[0]) {
                m[2] = m[1];
                m[1] =  m[0];
                m[0] = num;
            } else if (m[1] == null || num > m[1] ) {
                if (m[0] == num)  continue;
                m[2] = m[1];
                m[1] = num;
            } else if ((m[2] == null || m[2] < num )  && m[1] != num ) {
                m[2] = num;
            }
        }
        return m[2] == null ? m[0] : m[2];
    }


    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (v1, v2) -> {if (v1[0] == v2[0]) return v1[1] - v2[1]; return v2[0] - v1[0];});
//        Arrays.sort(people, Comparator.<int[]>comparingInt(a -> a[0]).reversed().thenComparing(v -> v[1]));
        List<int[]> list = new ArrayList<>(people.length);
        for (int[] p : people) {
            // 直接插入到 k 指定的索引位置，省略了你原来的内层 for 循环
            list.add(p[1], p);
        }
        return list.toArray(new int[list.size()][2]);
    }


    public String toHex(int num) {
        if (num ==0 ) return "0";
        StringBuilder sb = new StringBuilder(8);
        while (num != 0 && sb.length() < 8) {
            int digit = num & 0xf;
            num >>= 4;
            sb.append((char) (digit < 10 ? digit + 48 : digit + 87));
        }
        return sb.reverse().toString();
    }

    /**
     * 402. 移掉 K 位数字
     * <a href="https://leetcode.cn/problems/remove-k-digits">402. 移掉 K 位数字</a>
     * @param num num
     * @param k k
     * @return ans
     */
    public String removeKdigits(String num, int k) {
        int n = num.length();
        if (k >= n) {
            return "0";
        }
        // 单调栈：保证栈内字符非递减。当当前字符比栈顶小且还能删除时，弹出栈顶（删除左侧较大的数字能让结果更小）
        char[] stack = new char[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            char c = num.charAt(i);
            while (top > 0 && k > 0 && stack[top - 1] > c) {
                top--;
                k--;
            }
            stack[top++] = c;
        }
        // 若仍可删除，此时栈是非递减的，直接从末尾截断即可
        top -= k;

        // 去除前导 0
        int start = 0;
        while (start < top && stack[start] == '0') {
            start++;
        }
        return start == top ? "0" : new String(stack, start, top - start);
    }

    /**
     * 401. 二进制手表
     *<a href="https://leetcode.cn/problems/binary-watch">401. 二进制手表</a>
     * 这道题的数据规模实在太小了（一天只有 $12 \times 60 = 720$ 分钟）。
     * 如果我们不写复杂的递归回溯，而是直接遍历这 720 个时间点，利用位运算 Integer.bitCount() 来数它们二进制里有多少个 1，不仅代码极短，而且几乎没有任何递归压栈开销
     * @param turnedOn n
     * @return ans
     */
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        // 直接枚举 12 * 60 种情况
        for (int h = 0; h < 12; h++) {
            for (int m = 0; m < 60; m++) {
                // Integer.bitCount 属于 JVM 底层硬件级别的优化，速度快
                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn) {
                    ans.add(h + ":" + (m < 10 ? "0" + m : m));
                }
            }
        }
        return ans;
    }


    int[] bits = new int[]{1, 2, 4, 8, 1, 2, 4, 8, 16, 32};
    public List<String> readBinaryWatch2(int turnedOn) {
        if (turnedOn >= 9) { return Collections.emptyList(); }
        List<String> ans = new ArrayList<>();
        readBinaryWatch(turnedOn, 0, 0, 0 , ans);
//        Collections.sort(ans);
        return ans;
    }

    public void readBinaryWatch(int turnedOn, int idx, int curHour, int curMin, List<String> ans) {
        // 越界剪枝：小时不能 >= 12，分钟不能 >= 60
        if (curHour >= 12 || curMin >= 60) {
            return;
        }
        // 2. 剩余灯数不足剪枝：剩下的坑位不够填满 turnedOn
        if (10 - idx < turnedOn) {
            return;
        }
        if (turnedOn == 0) {
            ans.add(curHour + ":" + (curMin < 10 ? "0" + curMin : curMin));
            return ;
        }
        for (int i = idx; i < bits.length; i++) {
            if (i < 4) { // 前4个元素是小时
                readBinaryWatch(turnedOn - 1, i + 1, curHour + bits[i], curMin, ans);
            } else { // 后6个元素是分钟
                readBinaryWatch(turnedOn - 1, i + 1, curHour, curMin + bits[i], ans);
            }
        }
    }


    /**
     * 400. 第 N 位数字
     * <a href="https://leetcode.cn/problems/nth-digit/">400. 第 N 位数字</a>
     * @param n n
     * @return ans
     */
    public int findNthDigit(int n) {
        if(n < 10) return n;
        int[] m =  new int[10];
        m[1] = 9;
        int j = 1;
        while(m[j] < n) {
            m[j + 1] = (int) (m[j] + Math.pow(10, j) * 9 * (j + 1)) ;
            j++;
        }
        int re = n - m[j -1] -1;
        int start = (int) Math.pow(10, j -1);
        // 对应的数字
        int num = start + re / j ;
        // 对应第几位
        int b = re % j;
        return (num / (int)(Math.pow(10, j - b - 1))) % 10;
//        return Integer.toString(num).charAt(b) - '0';
    }

    public void union(int[] parent, int index1, int index2) {
        parent[find(parent, index1)] = find(parent, index2);
    }

    public int find(int[] parent, int index) {
        while (parent[index] != index) {
            parent[index] = parent[parent[index]];
            index = parent[index];
        }
        return index;
    }

    public boolean equationsPossible(String[] equations) {
        int[] parent = new int[26];
        for (int i = 0; i < 26; i++) {
            parent[i] = i;
        }
        for (String str : equations) {
            if (str.charAt(1) == '=') {
                int index1 = str.charAt(0) - 'a';
                int index2 = str.charAt(3) - 'a';
                union(parent, index1, index2);
            }
        }
        for (String str : equations) {
            if (str.charAt(1) == '!') {
                int index1 = str.charAt(0) - 'a';
                int index2 = str.charAt(3) - 'a';
                if (find(parent, index1) == find(parent, index2)) {
                    return false;
                }
            }
        }
        return true;
    }



    Map<Integer, Integer> replaceMap = new HashMap<>();
    public int integerReplacement(int n) {
        if (n == 1  ) return 0;
        if (replaceMap.containsKey(n)) return replaceMap.get(n);
        int t;
        if ((n & 1) == 0)  {
            t = integerReplacement(n >> 1) + 1;
        } else {
            t = 2 + Math.min(integerReplacement(n / 2), integerReplacement(n / 2 + 1));
        }
        replaceMap.put(n, t);
        return replaceMap.get(n);
     }

        static class IntervalClass {
            public int idx;
            public int[] interval;
            IntervalClass(int idx, int[] interval) {
                this.idx = idx;
                this.interval = interval;
            }
        }

    public int[] findRightInterval(int[][] intervals) {
        IntervalClass[] obj = new IntervalClass[intervals.length];
        for (int i = 0; i <intervals.length; i++) {
            obj[i] = new IntervalClass(i, intervals[i]);
        }
        Arrays.sort(obj, (a, b) -> {if (a.interval[0] == b.interval[0]) return a.interval[1] - b.interval[1];  return a.interval[0] - b.interval[0];});
        int[] ans = new int[intervals.length];
        Arrays.fill(ans, -1);
        for (int i = 0; i < intervals.length; i++) {

        // 二分
            int left = 0;
            int right = intervals.length - 1;
            int target = -1;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (obj[mid].interval[0]  >= intervals[i][1]) {
                    target = obj[mid].idx;
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            ans[i] = target;
// 普通查找
//            for (int j = i ; j < intervals.length ; j++) {
//                if (obj[j].interval[0] >=  obj[i].interval[1] ) {
//                        ans[obj[i].idx] = obj[j].idx;
//                    break;
//                }
//            }
    }
        return ans;
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0 ) return 0;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int ans = 1;
        int right = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= right) {
                right = intervals[i][1];
                ans++;
            }
        }
        return intervals.length - ans;
    }


    public int countBattleships(char[][] board) {
        int ans = 0;
        for(int i = 0; i < board.length ; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'X') {
                    if (i > 0 && board[i - 1][j] == 'X') continue;
                    if (j > 0 && board[i][j - 1] == 'X') continue;
                    ans++;
                }
            }
        }
        return ans;
    }

    public int lastRemaining(int n) {
        int a1 = 1;
        int k = 0, cnt = n, step = 1;
        while (cnt > 1) {
            if ((k & 1) == 0) {
                a1 += step;
            } else if ( (cnt & 1) == 1) {
                a1 += step;
            }
            k++;
            cnt >>=1;
            step <<=1;
        }
        return a1;
    }


    public int firstUniqChar(String s) {
        if (s == null || s.isEmpty()) return -1;
        int[] c  = new int[26];
        for (int i = 0; i < s.length(); i++) {
            c[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (c[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }

    public List<Integer> lexicalOrder(int n) {
        if (n < 1) return new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int num = 1;
        for (int i = 1; i <= n; i++) {
            ans.add(num);
            // 先尝试在最后一位添加0，这个是下一个最小的字典序数字，例如从 1，10， 然后尝试20的时候跳过
            if (num * 10 <= n) {
                num *= 10;
            } else {
                // 对于n=13
                // 如果累加到9了，那么就需要前一位+1，所以num/10得到前一位 ++， 例如 遍历获取 2-9
                // 如果累加的时候已经大于n了，就需要前一位加一， 遍历获取 11-13
                while( num % 10 == 9  || num + 1 > n) {
                    num /= 10;
                }
                num++;
            }
        }
        return ans;
    }


    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int left = matrix[0][0];
        int right = matrix[n-1][n-1];
        while(left < right) {
            int mid = left + (right - left) / 2;
            if(checkMidNums(matrix, k, mid)) {
                right = mid ;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

     boolean checkMidNums(int[][] matrix, int k, int mid) {
        int n = matrix.length;
        int i = n -1, j = 0, num = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= mid) {
                num += i+1;
                j++;
            } else {
                i--;
            }
        }
        return num >= k;
     }

        public int kthSmallest2(int[][] matrix, int k) {
        PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.<int[]>comparingInt(v -> v[0]));
        int n = matrix.length;
        for(int i = 0; i < n; i++) {
            queue.offer(new int[]{matrix[i][0], i, 0});
        }
        for(int i = 1; i < k ; i++) {
            int[] cur = queue.poll();
            if (cur != null && cur[2] < n - 1) {
                queue.offer(new int[] {matrix[cur[1]][cur[2] + 1], cur[1], cur[2] + 1});
            }
        }
        return Objects.requireNonNull(queue.poll())[0];
    }


    public int combinationSum4(int[] nums, int target) {
        if (nums.length == 0) {return 0;}
        int[] memo = new int[1001];
        Arrays.fill(memo, -1);
        return combinationSum4Dfs(nums, target, memo);
    }

    public int combinationSum4Dfs(int[] nums, int target, int[] memo) {
        if (target < 0 ) return 0;
        if (memo[target] != -1 ) return memo[target];
        if (target == 0) return 1;
        int cnt = 0;
        for (int num : nums) {
            int t = combinationSum4Dfs(nums, target - num, memo);
            cnt += t;
        }
        memo[target] = cnt;
        return cnt;
    }

    public int wiggleMaxLength(int[] nums) {
        if (nums.length < 2) {
            return nums.length;
        }
        int up  =1, down = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                    up = Math.max(up, down + 1);
            } else  if (nums[i] < nums[i - 1]) {
                down = Math.max(down, up + 1);
            }
        }
        return Math.max(up, down);
    }


    /**
     * 375. 猜数字大小 II
     * <a href="https://leetcode.cn/problems/guess-number-higher-or-lower-ii">375. 猜数字大小 II</a>
     * 第一种dp 官方答案，第二重dfs更容易理解
     * @param n n
     * @return ans
     */
    public int getMoneyAmount(int n) {
        // 严格使用 n + 1 的空间
        int[][] dp = new int[n+1][n +1];
        // 从下往上遍历起点 i
        for (int i = n-1; i > 0; i--) {
            // 从左往右遍历终点 j
            for (int j = i+1; j <= n; j++) {
                // 【核心微调】：先假设第一次猜最大值 j，此时右边没有数字，开销为 j + dp[i][j-1]
                dp[i][j] = j + dp[i][j-1];
                // 然后让 k 只遍历到 j - 1，这样 k + 1 最大就是 j，永远不会越界
//                关于为什么k<j即可，
//                当k=j时 cost = j + max(cost[i,j-1], cost[j+1,j]) = j + max(cost[i,j-1], 0) = j + cost[i,j-1]
//                当k=j-1时 cost = j-1 + max(cost[i,j-2], cost[j,j]) = j-1 + max(cost[i,j-2], 0) = j-1 + cost[i,j-2]
//                后者显然小于前者，故无需考虑k=j的情况
                for (int k = i; k < j; k++) {
                    int cost = k + Math.max(dp[i][k-1], dp[k+1][j]);
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[1][n];
    }

    public int getMoneyAmount2(int n) {
        int[][] memo = new int[n + 1][n + 1];
        return getMoneyAmountDfs(1, n, memo);
    }

    int getMoneyAmountDfs(int i, int j, int[][] memo) {
        if (i>=j) return 0;
        if (memo[i][j] != 0 ) return memo[i][j];
        int cost = Integer.MAX_VALUE;
        for (int k = i; k <= j; k++) {
            int c = k + Math.max(getMoneyAmountDfs(i, k - 1, memo), getMoneyAmountDfs(k + 1, j, memo));
            cost = Math.min(cost, c);
        }
        memo[i][j] = cost;
        return cost;
    }



    int guess(int num) {
        return 0;
    }

    public int guessNumber(int n) {
        int low = 1;
        int high = n;
        while(low <= high) {
            int mid = low + (high - low)/2;
            int guess = guess(mid);
            if(guess == 0) {
                return mid;
            }  else if(guess == -1) {
                high = mid - 1;
            }  else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public List<List<Integer>> kSmallestPairs0(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> q = new PriorityQueue<>(k,Comparator.<int[]>comparingInt(l -> nums1[l[0]] + nums2[l[1]]));
        for (int i = 0; i < Math.min(nums1.length, k); i++) {
            q.offer(new int[]{i, 0});
        }
        List<List<Integer>> ans = new ArrayList<>();

        while (k-- > 0 && !q.isEmpty()) {
            int[] peek = q.poll();
            ans.add(List.of(nums1[peek[0]], nums2[peek[1]]));

            if (peek[1] + 1 < nums2.length ) {
                q.offer(new int[]{peek[0], peek[1] + 1} );
            }
        }
        return ans;
    }

    public List<List<Integer>> kSmallestPairs2(int[] nums1, int[] nums2, int k) {
        PriorityQueue<List<Integer>> lists = new PriorityQueue<>(Comparator.<List<Integer>>comparingInt(l -> l.get(0) + l.get(1)).reversed());
        for (int value : nums1) {
            for (int j = 0; j < nums2.length; j++) {
                ArrayList<Integer> cur = new ArrayList<>();
                cur.add(value);
                cur.add(nums2[j]);
                if (lists.size() < k) {
                    lists.add(cur);
                    continue;
                }
                List<Integer> peek = lists.peek();
                if (peek != null && peek.get(0) + peek.get(1) <= cur.get(0) + cur.get(1)) {
                    if (j == 0) {
                        return new ArrayList<>(lists);
                    }
                    break;
                }
            }
        }
        return new ArrayList<>(lists);
    }

    public int getSum(int a, int b) {
        while (b != 0 ) {
            int  carry = (a & b) << 1;
            a ^= b;
            b = carry;
        }
        return a;
    }

    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int maxVal = 0, maxSize = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 ) { dp[i] = Math.max(dp[i], dp[j] + 1); }
            }
            if (dp[i] > maxSize) {
                maxSize = dp[i];
                maxVal = nums[i];
            }
        }
        // 第 2 步：倒推获得最大子集
        List<Integer> ans = new ArrayList<>();
        // 如果答案只有一个，不需要遍历，返回第一就行
        if (maxSize == 1) {
            ans.add(nums[0]);
            return ans;
        }

        for (int i = n - 1; i >=0 && maxSize > 0 ; i--) {
            if (dp[i] == maxSize && maxVal % nums[i] == 0) {
                ans.add(nums[i]);
                maxVal = nums[i];
                maxSize--;
            }
        }
        return ans;
    }




    public boolean isPerfectSquare(int num) {
        int left = 1, right = num;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long)mid * mid;
            if (square == num) {
                return true;
            }
            if (square < num) {
                left = mid + 1;
            } else  {
                right = mid - 1;
            }
        }
        return false;
    }



    /**
     * 365. 水壶问题
     * <a href="https://leetcode.cn/problems/water-and-jug-problem">365. 水壶问题</a>
     * @param x x
     * @param y y
     * @param target target
     * @return ans
     */
    public boolean canMeasureWater2(int x, int y, int target) {
        if (target == 0 ) {return true;}
        if (x + y < target ) { return false;}
        return target % gcd(x,y) == 0;
    }

    public boolean canMeasureWater(int x, int y, int target) {
        Deque<int[]> queue = new LinkedList<>();
        Set<Long> visited = new HashSet<>();
        queue.offer(new int[]{0, 0});
         while (!queue.isEmpty()) {
            int[] pop = queue.pop();
            int remainX = pop[0];
            int remainY = pop[1];
            long hash = ((long) remainX << 32) | remainY;
            if (visited.contains(hash)) {continue;}
            // visited
            visited.add(hash);
            if (remainX == target || remainY == target || remainX + remainY == target) {return true;}
            // add state
            queue.offerLast(new int[]{0, remainY});
            queue.offerLast(new int[]{remainX, 0});
            queue.offerLast(new int[]{x, remainY});
            queue.offerLast(new int[]{remainX, y});
            // x > y
            int x1 = Math.min(remainX, y - remainY);
            queue.offerLast(new int[]{remainX - x1, remainY + x1});
            // y ->x
            int y1 = Math.min(remainY, x - remainX);
            queue.offerLast(new int[]{remainX + y1,  remainY - y1});
        }
        return false;
    }

    public int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }



    /**
     * 357. 统计各位数字都不同的数字个数
     * <a href="https://leetcode.cn/problems/count-numbers-with-unique-digits/">357. 统计各位数字都不同的数字个数</a>
     * 对于d位数不同数字的个数，d>=2,使用排列组合 ，最高位可选 9,次低位8，然后9-i，到1，
     * 例如 d=3，就是 9*9*8
     *     d=4，就是 9*9*8*7
     *     d=5，就是 9*9*8*7*6
     * 最后累加1-d位数的不同个数就是答案了
     * @param n n
     * @return ans
     */
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0 ) return 1;
        if (n == 1) return 10;
        int ans = 10, cur = 9;
        for (int i = 0; i < n - 1; i++) {
            cur *= (9 - i);
            ans += cur;
        }
        return ans;
    }


    public int[] intersect(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) { return intersect(nums2, nums1); }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums1) {
            map.compute(i, (k, v) -> v == null ? 1 : v + 1);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i : nums2) {
            Integer value = map.computeIfPresent(i, (k, v) -> v - 1);
            if (value !=null && value >=0) {
                ans.add(i);
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    public int[] intersection(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) { return intersection(nums2, nums1); }
            Set<Integer> set = new HashSet<>();
        for (int num : nums1) {
            set.add(num);
        }
        Set<Integer> ansSet = new HashSet<>();
        for (int num : nums2) {
            if (set.contains(num)) {
                ansSet.add(num);
            }
        }
        return ansSet.stream().mapToInt(Integer::intValue).toArray();
    }

    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>(Map.Entry.comparingByValue());
        for (Map.Entry<Integer, Integer> integerIntegerEntry : map.entrySet()) {
            if (queue.size() < k) {
                queue.add(integerIntegerEntry);
            }  else {
                if (queue.peek() != null && queue.peek().getValue() < integerIntegerEntry.getValue()) {
                    queue.poll();
                    queue.add(integerIntegerEntry);
                }
            }
        }

        return queue.stream().mapToInt(Map.Entry::getKey).toArray();
    }


    /**
     * 343. 整数拆分
     * <a href="https://leetcode.cn/problems/integer-break">343. 整数拆分</a>
     * 给定一个正整数 n ，将其拆分为 k 个 正整数 的和（ k >= 2 ），并使这些整数的乘积最大化。
     * 返回 你可以获得的最大乘积 。
     * 大于1的数，只需要关注2，3 的拆分，4能拆分为2*2， 大于 4的数据，其实只需要按3拆分就行，
     * @param n n
     * @return ans
     */
    public int integerBreak(int n) {
        int[] dp = new int[n + 1];
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            dp[i] = Math.max(Math.max(2 * (i - 2), 2 * dp[i - 2]), Math.max(3 * (i - 3), dp[3] * dp[i - 3]));
        }
        return dp[n];
    }

    /**
     * 342. 4的幂
     * 给定一个整数，写一个函数来判断它是否是 4 的幂次方。如果是，返回 true ；否则，返回 false 。
     * 整数 n 是 4 的幂次方需满足：存在整数 x 使得 n == 4x
     * <a href="https://leetcode.cn/problems/power-of-four">342. 4的幂</a>
     * @param n n
     * @return ans
     */
    public boolean isPowerOfFour(int n) {
        // (n & (n - 1)) == 0 这个是判断是2次幂，保证只有1个1
        // 然后4的次幂在前面的条件下， 1是在 奇数位置的， 例如0 ， 4：100， 16：10000，通过mask确认偶数数位置是0就行
        // 如果是负整数，最高位可以为0，也符合条件
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x2aaaaaaa) == 0;
    }


    /**
     * <a href="https://leetcode.cn/problems/increasing-triplet-subsequence">334. 递增的三元子序列</a>
     * @param nums nums
     * @return f
     */
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        if (n < 3) {
            return false;
        }
        int first = nums[0], second = Integer.MAX_VALUE;
        for (int i = 1; i < n; i++) {
            if (nums[i] > second) {
                return true;
            } else if (nums[i] > first) {
                second = nums[i];
            } else {
                first = nums[i];
            }
        }
        return false;
    }

    /**
     * <a href="https://leetcode.cn/problems/wiggle-sort-ii/">324. 摆动排序 II</a>
     * @param nums 测试 [1,3,2,2,3,2]
     */
    public void wiggleSort2(int[] nums) {
            int[] arr = nums.clone();
            Arrays.sort(arr);
            int n = nums.length;
            int x = (n + 1) / 2;
            for (int i = 0, j = x - 1, k = n - 1; i < n; i += 2, j--, k--) {
                nums[i] = arr[j];
                if (i + 1 < n) {
                    nums[i + 1] = arr[k];
                }
            }
        }


    /**
     * <a href="https://leetcode.cn/problems/coin-change">322. 零钱兑换</a>
     * @param coins c
     * @param amount a
     * @return ans
     */
    public int coinChange(int[] coins, int amount) {
       int[] dp = new int[amount + 1];
       Arrays.fill(dp, amount + 1);
       dp[0] = 0;
       for(int i = 1; i <= amount; i++) {
           for (int coin : coins) {
               if (coin <= i) {
                   dp[i] = Math.min(dp[i], dp[i - coin] + 1);
               }
           }
       }
       return dp[amount] > amount ? -1 : dp[amount];
    }

    /**
     * <a href="https://leetcode.cn/problems/bulb-switcher">319. 灯泡开关</a>
     * 第 i 个灯泡状态的修改次数等于 i 的约数个数，当 i 的约数个数为 偶数 时，第 i 个灯泡的状态等价于没有修改（关闭状态）；
     * 当 i 的约数个数为 奇数 时，第 i 个灯泡的状态等价于修改一次（打开状态）
     * 有个推论：约数个数为 奇数 的正整数一定是一个完全平方数！
     * 问题转为 n 个正整数(1, 2, ..., n) 中有多少完全平方数？ 而n中完全平方数个数 答案为 int(sqrt(n)) ， +0.5 是处理精度问题
     * 大概说明这个结论：设P,A,B 为正整数，如果 P=A*B，则A和B为P的因数，因数A和B总是成对出现，是如果他们相等呢？这个时候他们一起只会为因数的个数贡献 1
     *                P=A*A，这种情况对于P来说最多只能出现1次，而这种情况只可能出现在完全平方数中，只有完全平方数的因数的个数是奇数个
     * @param n n
     * @return 亮灯数
     */
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n + 0.5);
    }


    public int maxProduct(String[] words) {
        int ans = 0;
        Arrays.sort(words, Comparator.nullsLast(Comparator.comparingInt(String::length).reversed()));
        int[] masks = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            masks[i] = letterMask(words[i]);
        }
        for (int i = 0; i <words.length -1; i++) {
            for (int j = i+1; j < words.length; j++) {
                // 没有交集的情况
                if ((masks[i] & masks[j]) ==0 ) {
                    ans = Math.max(ans, words[i].length() * words[j].length());
                    break;
                }
            }
        }
        return ans;
    }

    public static int letterMask(String word) {
        int wordMask = 0;
        for (int i = 0, len = word.length(); i < len; i++) {
            // 将对应字母的位置为 1
            wordMask |= (1 << (word.charAt(i) - 'a'));
        }
        return wordMask;
    }

    public static boolean hasCommonLetter(String... words) {
        if (words == null || words.length < 2) return false;

        int mask = 0xFFFFFFFF;

        for (String word : words) {
            int wordMask = 0;
            for (int i = 0, len = word.length(); i < len; i++) {
                // 将对应字母的位置为 1
                wordMask |= (1 << (word.charAt(i) - 'a'));
            }
            // 求所有单词掩码的交集
            mask &= wordMask;

            // 交集已为空，无需继续处理后续单词，直接返回
            if (mask == 0) return false;
        }
        return true;
    }

    public boolean canReach(String s, int minJump, int maxJump) {
        if (minJump > s.length() || maxJump < minJump) {
            return false;
        }
        int len = s.length();
        boolean[] dp = new boolean[len];
        dp[0] = s.charAt(0) == '0';
        for (int i = 1; i < minJump; i++) {
            dp[i] = false;
        }
        int cur = 0 ;
        for (int i = minJump ; i < len; i++) {
            if (maxJump == minJump) {dp[i] = s.charAt(i) == '0' && dp[i-maxJump] ;continue;}
            int a = i - maxJump - 1;
            if (a >= 0 && dp[a]) cur--;
            int b = i - minJump;
            if (b < len && dp[b]) cur++;
            dp[i] = s.charAt(i) == '0' &&  cur > 0 ;
        }
        return dp[s.length() - 1];
    }

    public int furthestDistanceFromOrigin(String moves) {
        int r = 0, l = 0;
        for (int i = 0; i < moves.length(); i++) {
            switch (moves.charAt(i)) {
                case 'R': r++; break;
                case 'L': l++; break;
                default:  break;
            }
        }
        if (r > l) return  moves.length() - 2 * l;
        else if (l > r) return  moves.length()- 2 *r ;
        else return moves.length() - r - l;
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<List<Integer>> queue = new PriorityQueue<>(
                  Comparator.<List<Integer>>comparingInt(o -> o.get(0) +  o.get(1)).reversed());
        int pre = Integer.MAX_VALUE;
        for (int value : nums1) {
            if (queue.size() >= k && value >= pre) {
                break;
            }
            for (int j = 0; j < nums2.length; j++) {
                int i1 = nums2[j];
                if (queue.size() < k) {
                    queue.add(List.of(value, i1));
                    continue;
                }
                List<Integer> peek = queue.peek();
                if (peek.get(0) + peek.get(1) <= value + i1) {
                    if (j == 0) return new ArrayList<>(queue);
                    break;
                }
                queue.poll();
                queue.add(List.of(value, i1));
            }
        }
       return new ArrayList<>(queue);
    }

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            priorityQueue.add(stone);
        }
        while (priorityQueue.size() > 1) {
            int a = priorityQueue.poll();
            int b = priorityQueue.poll();
            int diff = Math.abs(a - b);
            if (diff > 0) {
                priorityQueue.add(diff);
            }
        }
        return !priorityQueue.isEmpty() ? priorityQueue.poll():0;
    }

    public boolean canBeEqual(String s1, String s2) {
        char[] c1 = new char[]{s1.charAt(0),s1.charAt(2)};
        char[] c2 = new char[]{s2.charAt(0),s2.charAt(2)};
        Arrays.sort(c1);
        Arrays.sort(c2);
        if (!Arrays.equals(c1, c2)) return false;
        c1 = new char[]{s1.charAt(1),s1.charAt(3)};
        c2 = new char[]{s2.charAt(1),s2.charAt(3)};
        Arrays.sort(c1);
        Arrays.sort(c2);
        return Arrays.equals(c1, c2);
    }

    public int binaryGap(int n) {
        String binaryString = Integer.toBinaryString(n);
        int ans = 0;
        int idx = 0 ;
        while(idx < binaryString.length() && binaryString.charAt(idx) != '1') { idx++;}
        for (int i = idx +1; i < binaryString.length(); i++) {
            if (binaryString.charAt(i) == '1') {
                ans = Math.max(ans, i - idx);
                idx = i;
            }
        }
        return ans;
    }


    public List<String> buildArray(int[] target, int n) {
        int i = 1;
        List<String> list = new ArrayList<>();
        for (int nums : target) {
            for (; i <= n; i++) {
                list.add("Push");
                if (nums == i) {
                    i++;
                    break;
                } else {
                    list.add("Pop");
                }
            }
        }
        return list;
    }


    public List<Integer> findDisappearedNumbers(int[] nums) {
        int l = nums.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < l; ) {
            if (nums[i] != i + 1 && nums[i] != nums[nums[i] - 1]) {
                swap(nums, nums[i - 1], i);
            } else {
                i++;
            }
        }
        for (int i = 0; i < l; i++) {
            if (nums[i] != i + 1) {
                ans.add(i + 1);
            }
        }
        return ans;
    }

    public int[] smallerNumbersThanCurrent(int[] nums) {
        int l = nums.length;
        int[] cnt = new int[101];
        for (int num : nums) {
            cnt[num]++;
        }
        for (int i = 1; i < 101; i++) {
            cnt[i] += cnt[i - 1];
        }
        int[] res = new int[l];
        for (int i = 0; i < l; i++) {
            res[i] = nums[i] == 0 ? 0 : cnt[nums[i] - 1];
        }
        return res;
    }

    public int[] smallerNumbersThanCurrent2(int[] nums) {
        int l = nums.length;
        int[] res = new int[l];
        for (int i = 0; i < l; i++) {
            for (int j = i + 1; j < l; j++) {
                if (nums[i] > nums[j]) {
                    res[i]++;
                } else if (nums[i] < nums[j]) {
                    res[j]++;
                }
            }
        }
        return res;
    }


    public int[] findErrorNums(int[] nums) {
        int[] ans = new int[2];
        for (int i = 0; i < nums.length; ) {
            if (nums[i] != i + 1 &&  nums[i] != nums[nums[i] - 1]) {
                swap(nums, i, nums[i] - 1);
            } else i++;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i + 1) {
                ans[0] = nums[i];
                ans[1] = i + 1;
                break;
            }
        }
        return ans;
    }


    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] dp = new int[n + 1];
        int m = primes.length;
        int[] pointers = new int[m];
        long[] nums = new long[m];
        Arrays.fill(nums, 1);
        for (int i = 1; i <= n; i++) {
            long min = Arrays.stream(nums).min().getAsLong();
            dp[i] = Math.toIntExact(min);
            for (int j = 0; j < m; j++) {
                if (nums[j] == min) {
                    pointers[j]++;
                    nums[j] = (long) dp[pointers[j]] * primes[j];
                }
            }
        }
        return dp[n];
    }


    /**
     * 309. 买卖股票的最佳时机含冷冻期
     * <a href="https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-with-cooldown">309. 买卖股票的最佳时机含冷冻期</a>
     * @param prices p
     * @return ans
     */
    public int maxProfit(int[] prices) {
        if( prices.length < 2) return 0;
        int f0 = -prices[0];
        int f1 = 0, f2= 0;
        int nf0,nf1, nf2;
        for (int i = 1; i < prices.length; i++) {
            nf0 = Math.max(f0, f2 - prices[i]);
            nf1 = f0 + prices[i];
            nf2 = Math.max(f1, f2);
            f0 = nf0;
            f1 = nf1;
            f2 = nf2;
        }
        return Math.max(f1, f2);
    }


    /**
     * 300. 最长递增子序列
     * <a href="https://leetcode.cn/problems/longest-increasing-subsequence">300. 最长递增子序列</a>
     * @param nums nums
     * @return ans
     */
    public int lengthOfLIS(int[] nums) {
        int len = 1, n = nums.length;
        if (n == 0) {
            return 0;
        }
        int[] d = new int[n + 1];
        d[len] = nums[0];
        for (int i = 1; i < n; ++i) {
            if (nums[i] > d[len]) {
                d[++len] = nums[i];
            } else {
                int l = 1, r = len, pos = 0; // 如果找不到说明所有的数都比 nums[i] 大，此时要更新 d[1]，所以这里将 pos 设为 0
                while (l <= r) {
                    int mid = (l + r) >> 1;
                    if (d[mid] < nums[i]) {
                        pos = mid;
                        l = mid + 1;
                    } else {
                        r = mid - 1;
                    }
                }
                d[pos + 1] = nums[i];
            }
        }
        return len;
    }

    public int lengthOfLIS2(int[] nums) {
        if (nums.length ==0) return 0;
        int[] dp = new int[nums.length];
        int ans = 1;
        dp[0] = 1;
        for (int i = 1; i < nums.length; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j])
                    dp[i] = Math.max(dp[j] + 1, dp[i]);
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }


    /**
     * 294. 翻转游戏 II
     * <a href="https://leetcode.cn/problems/flip-game-ii">294. 翻转游戏 II</a>
     * @param currentState state
     * @return ans
     */
    public boolean canWin(String currentState) {
        return canWin(new StringBuilder(currentState));
    }

    public boolean canWin(StringBuilder state) {
        int n = state.length();
        for (int i = 1; i < n; i++) {
            if (state.charAt(i) == '+' && state.charAt(i-1) == '+') {
                state.setCharAt(i, '-');
                state.setCharAt(i -1, '-');
                if (!canWin(state)) {
                    state.setCharAt(i, '+');
                    state.setCharAt(i -1, '+');
                    return true;
                }
                state.setCharAt(i, '+');
                state.setCharAt(i -1, '+');
            }
        }
        return false;
    }


    /**
     * 293. 翻转游戏
     * <a href="https://leetcode.cn/problems/flip-game">293. 翻转游戏</a>
     * @param currentState cs
     * @return ans
     */
    public List<String> generatePossibleNextMoves(String currentState) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder(currentState);
        for (int i = 1; i < currentState.length(); i++) {
            if (currentState.charAt(i-1) == '+' && currentState.charAt(i) == '+' ) {
                sb.setCharAt(i-1, '-');
                sb.setCharAt(i, '-');
                ans.add(sb.toString());
                sb.setCharAt(i-1, '+');
                sb.setCharAt(i, '+');
            }
        }
        return ans;
    }

    /**
     * 292. Nim 游戏
     * <a href="https://leetcode.cn/problems/nim-game">292. Nim 游戏</a>
     * @param n n
     * @return ans
     */
    public boolean canWinNim(int n) {
            if (n <4) return true;
            return n % 4 != 0;
    }

    /**
     * 287. 寻找重复数
     * <a href="https://leetcode.cn/problems/find-the-duplicate-number">287. 寻找重复数</a>
     * @param nums nums
     * @return ans
     */
    public int findDuplicate(int[] nums) {
        int slow = 0, fast = 0;
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = 0;
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public int findDuplicate2(int[] nums) {
        int i =0;
        while (i < nums.length) {
            if (nums[i] -1 != i) {
                if (nums[i] == nums[nums[i] -1]) {
                    return nums[i];
                }
                swap(nums, i , nums[i] -1);
                continue;
            }
            i++;
        }
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] -1 != j) {
                return nums[j];
            }
        }
        return -1;
    }


    /**
     * 283. 移动零
     * <a href="https://leetcode.cn/problems/move-zeroes/">283. 移动零</a>
     * @param nums nums
     */
    public void moveZeroes(int[] nums) {
     int l = 0, r = 0;
     while ( r < nums.length) {
         if (nums[r] != 0) swap(nums, l++, r);
         r++;
     }
    }

    /**
     * 280. 摆动排序
     * <a href="https://leetcode.cn/problems/wiggle-sort/">280. 摆动排序</a>
     * @param nums nums
     */
    public void wiggleSort(int[] nums) {
        for (int i = 0; i < nums.length -1; i++) {
            if ( (i % 2 == 0  && nums[i] > nums[i+1] )
                   || (i % 2 == 1 && nums[i] < nums[i +1])
            ) {
                swap(nums, i, i+1);
            }
        }
    }



    /**
     * 279. 完全平方数
     * <a href="https://leetcode.cn/problems/perfect-squares">279. 完全平方数</a>
     * 其实答案只有 1-4， 有数学公式
     * @param n n
     * @return ans
     */
    public int numSquares(int n) {
        int[] f = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int minn = n;
            for (int j = 1; j * j <= i; j++) {
                minn = Math.min(minn, f[i - j * j]);
            }
            f[i] = minn + 1;
        }
        return f[n];
    }


    public int numSquares2(int n) {
        if (n <= 0) return 0;
        if (n < 4) return n;
        int square = n;
        int sqrt = (int)Math.sqrt(n);
        for (int i = sqrt; i > 1 ; i--) {
            int curSquare = 0;
            int c = 0 ;
            while(n -(c + i * i) >= 0 )  {c += i*i; curSquare ++;}
             curSquare += numSquares(n - c);
            if (curSquare < square) square = curSquare;
            else return square;
        }
        return square;
    }


    /**
     * 278. 第一个错误的版本
     * <a href="https://leetcode.cn/problems/first-bad-version/">278. 第一个错误的版本</a>
     * @param n n
     * @return ans
     */
    public int firstBadVersion(int n) {
        int start = 1, end = n;
        while (start <= end) {
            int mid = (end - start) /2 + start;
            boolean f = isBadVersion(mid);
            if (f) {
                end = mid -1;
            } else {
                start = mid +1;
            }
        }
        return start;
    }
    boolean isBadVersion(int n) {return true;}

    /**
     * 276. 栅栏涂色
     * <a href="https://leetcode.cn/problems/paint-fence">276. 栅栏涂色</a>
     * @param n n
     * @param k k
     * @return ans
     */
    public int numWays(int n, int k) {
        if (n == 1) return k;
        if (n == 2) return k*k;
        int p1 = k, p2 = k*k, t = 0;
        for (int i = 3; i <= n; i++) {
            t = (k -1) * (p1 + p2);
            p1 = p2;
            p2 = t;
        }
        return p2;
    }


    /**
     * 274. H 指数
     * <a href="https://leetcode.cn/problems/h-index/">274. H 指数</a>
     * @param citations c
     * @return ans
     */
    public int hIndex(int[] citations) {
       Arrays.sort(citations);
       int n = citations.length;
        for (int i = n ; i > 0 ; i--) {
            if (citations[n-i] >= i) {
                return i;
            }
        }
        return 0;
    }


    /**
     * 268. 丢失的数字
     * <a href="https://leetcode.cn/problems/missing-number/">268. 丢失的数字</a>
     * 方法一是计算0-n的总和 - 数组的总和， 就会得到缺失的数字
     * 方法二是异或一次数组的，然后再异或0-n，缺失的就是数字就是结果，因为出现两次的被异或为0了
     * @param nums nums
     * @return ans
     */
    public int missingNumber(int[] nums) {
        long sum = 0;
        long n = nums.length;
        for (int num : nums) {
            sum += num;
        }
        return (int)(n * (n + 1) / 2 - sum);
    }

    public int missingNumber2(int[] nums) {
        int xor = 0;
        int n = nums.length;
        for (int num : nums) {
            xor ^= num;
        }
        for (int i = 0; i <= n; i++) {
            xor ^= i;
        }
        return xor;
    }



    public boolean isUgly(int n) {
        if (n < 1) return false;
        while (n > 1) {
            if (n % 2 == 0) n /= 2;
            else if (n % 3 == 0) n /= 3;
            else if (n % 5 == 0) n /= 5;
            else return false;
        }
        return true;

    }

    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        int i2 = 1, i3 = 1, i5 = 1;
        for (int i = 1; i < n; i++) {
            int min = Math.min(Math.min(dp[i2] * 2, dp[i3] * 3),  dp[i5] * 5);
            dp[i] = min;
            if (dp[i] == dp[i2] * 2) {
                i2++;
            }
            if (dp[i] == dp[i3] * 3) {
                i3++;
            }
            if (dp[i] ==  dp[i5] * 5) {
                i5++;
            }
        }
        return dp[n - 1];
    }


    /**
     * 260. 只出现一次的数字 III
     * <a href="https://leetcode.cn/problems/single-number-iii/">260. 只出现一次的数字 III</a>
     * @param nums
     * @return
     */
    public int[] singleNumber3(int[] nums) {
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }
        int lsb = (xor == Integer.MIN_VALUE ? xor : xor & -xor);
        int n1 = 0, n2 = 0;
        for (int num : nums) {
            if ((num & lsb) != 0 ) {
                n1 ^= num;
            } else {
                n2 ^= num;
            }
        }
        return new int[]{n1, n2};
    }


    /**
     * 259. 较小的三数之和
     * <a href="https://leetcode.cn/problems/3sum-smaller">259. 较小的三数之和</a>
     * @param nums nuns
     * @param target target
     * @return ans
     */
    public int threeSumSmaller(int[] nums, int target) {
        if(nums == null || nums.length == 0) return 0;
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            int j = i+1, k = nums.length - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum >= target) {
                    k--;
                } else {
                    ans += k-j;
                    j++;
                }
            }
        }
        return ans;
    }



    /**
     * 258. 各位相加
     * <a href="https://leetcode.cn/problems/add-digits/">258. 各位相加</a>
     * @param num num
     * @return ans
     */
    public int addDigits(int num) {
        return (num - 1) % 9 + 1;
    }

    public int addDigits2(int num) {
        while (num > 9) {
            int x = num;
            num = 0;
            while (x > 0){
                num += x % 10;
                x = x/10;
            }
        }
        return num;
    }


    /**
     * 256. 粉刷房子
     * <a href="https://leetcode.cn/problems/paint-house">256. 粉刷房子</a>
     * @param costs c
     * @return ans
     */
    public int minCost(int[][] costs) {
        if (costs.length == 0) {return 0;}
        int dp0 =costs[0][0], dp1= costs[0][1], dp2= costs[0][2];
        int dp0New,dp1New;
        for (int i = 1; i < costs.length; i++) {
            dp0New =  Math.min(dp1, dp2)  + costs[i][0];
            dp1New = Math.min(dp0, dp2)  + costs[i][1];
            dp2 = Math.min(dp0, dp1)  + costs[i][2];
            dp0 = dp0New;
            dp1 = dp1New;
        }
        return Math.min(Math.min(dp0, dp1), dp2);
    }

    public int minCost2(int[][] costs) {
        if (costs.length == 0) {return 0;}
        int[][] dp = new int[costs.length][3];
        dp[0][0] = costs[0][0];
        dp[0][1] = costs[0][1];
        dp[0][2] = costs[0][2];
        for (int i = 1; i < costs.length; i++) {
            dp[i][0] = Math.min(dp[i - 1][1], dp[i - 1][2])  + costs[i][0];
            dp[i][1] = Math.min(dp[i - 1][0], dp[i - 1][2])  + costs[i][1];
            dp[i][2] = Math.min(dp[i - 1][0], dp[i - 1][1])  + costs[i][2];
        }
        return Math.min(Math.min(dp[costs.length - 1][0], dp[costs.length - 1][1]), dp[costs.length - 1][2]);
    }


    /**
     * 245. 最短单词距离 III
     * <a href="https://leetcode.cn/problems/shortest-word-distance-iii/">245.最短单词距离III</a>
     */
    public int shortestWordDistance(String[] wordsDict, String word1, String word2) {
        int n = wordsDict.length;
        int i1 = -1, i2 = -1;
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (wordsDict[i].equals(word1)) {
                i1 = i;
                ans = ( i2 != -1 && i1 != i2) ? Math.min(ans, Math.abs(i1 - i2)) : ans;
            }
            if (wordsDict[i].equals(word2)) {
                i2 = i;
                ans = (i1 !=-1 && i1 != i2) ? Math.min(ans, Math.abs(i1 - i2)) : ans;
            }
        }
        return ans;
    }

    /**
     * 243. 最短单词距离
     * <a href="https://leetcode.cn/problems/shortest-word-distance/description/">...</a>
     */
    public int shortestDistance(String[] wordsDict, String word1, String word2) {
        int n = wordsDict.length;
        int i1 = -1, i2 = -1;
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (wordsDict[i].equals(word1)) {
                i1 = i;
                ans = ( i2 != -1 ) ? Math.min(ans, Math.abs(i1 - i2)) : ans;
            } else if (wordsDict[i].equals(word2)) {
                i2 = i;
                ans = (i1 !=-1) ? Math.min(ans, Math.abs(i1 - i2)) : ans;
            }
        }
        return ans;
    }


    /**
     * 239. 滑动窗口最大值
     * https://leetcode.cn/problems/sliding-window-maximum/description/
     * @param nums 数组
     * @param k 窗口大小
     * @return ans
     */
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] ans = new int[nums.length - k + 1];
        Deque<Integer> queue = new LinkedList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > k -1   && queue.peekFirst() < i-k+1) {
                queue.pollFirst();
            }
            while (!queue.isEmpty() && nums[queue.peekLast()] < nums[i]) {
                queue.pollLast();
            }
            queue.offer(i);
            if (i >= k -1) {
                ans[i-k+1] = nums[queue.peek()];
            }
        }
        return ans;
    }

    /**
     * 238. 除自身以外数组的乘积
     * https://leetcode.cn/problems/product-of-array-except-self/description/
     * @param nums
     * @return
     */
    public int[] productExceptSelf(int[] nums) {
        long sum = 1;
        int zero = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0 ) {
                if (zero == 0) sum *= nums[i] == 0 ? 1 : nums[i];
                else {sum = 0; break;}
                zero++;
            } else {sum *= nums[i];}
        }
        int[] ans = new int[nums.length];
        // 两个0以上
        if (zero > 1) return ans;
        for (int i = 0; i < nums.length; i++) {
            // 没有0
          if (zero == 0) {
              ans[i] = (int)(sum / nums[i]);
              // 1个0
          } else if ( nums[i] == 0) {
              ans[i] = (int)sum;
          }
        }
        return ans;
    }


    /**
     * 229. 多数元素 II
     * https://leetcode.cn/problems/majority-element-ii/description/
     * @param nums
     * @return
     */
    public List<Integer> majorityElement2(int[] nums) {
        return Arrays.stream(nums).boxed()
                .collect(Collectors.groupingBy(v -> v, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > nums.length / 3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }


    /**
     * 223. 矩形面积
     * https://leetcode.cn/problems/rectangle-area
     *
     * @return int
     */
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        int x = calJiaoDistance(ax1, ax2, bx1, bx2);
        int y = calJiaoDistance(ay1, ay2, by1, by2);
        int a1 = (ax2 - ax1) * (ay2 - ay1);
        int a2 = (bx2 - bx1) * (by2 - by1);
        return a1 + a2 - x * y;
    }

    public int calJiaoDistance(int ax1, int ax2, int bx1, int bx2) {
        return Math.max(Math.min(ax2, bx2) - Math.max(ax1, bx1), 0);
    }

    public int calJiaoDistance2(int ax1, int ax2, int bx1, int bx2) {
        int[][] points = new int[2][2];
        if (ax1 <= bx1) {
            points[0][0] = ax1;
            points[0][1] = ax2;
            points[1][0] = bx1;
            points[1][1] = bx2;
        } else {
            points[0][0] = bx1;
            points[0][1] = bx2;
            points[1][0] = ax1;
            points[1][1] = ax2;
        }
        // 无相交
        if (points[1][0] >= points[0][1]) {
            return 0;
        }
        // 包含关系
        if (points[1][1] <= points[0][1]) {
            return points[1][1] - points[1][0];
        }
        return points[0][1] - points[1][0];
    }


    /**
     * 220. 存在重复元素 III
     * https://leetcode.cn/problems/contains-duplicate-iii
     *
     * @param nums
     * @param indexDiff
     * @param valueDiff
     * @return
     */
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        int left = 0;
        TreeSet<Integer> set = new TreeSet<>();
        set.add(nums[0]);
        for (int right = 1; right < nums.length; right++) {
            if (right - left > indexDiff) {
                set.remove(nums[left]);
                left++;
            }
            if (set.contains(nums[right])) {
                return true;
            }
            Integer ceiling = set.ceiling(nums[right] - valueDiff);
            if (ceiling != null && Math.abs(ceiling - nums[right]) <= valueDiff) {
                return true;
            }
            set.add(nums[right]);
        }
        return false;
    }


    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer idx = map.get(nums[i]);
            if (idx != null && Math.abs(idx - i) <= k) {
                return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }


    /**
     * 217. 存在重复元素
     * https://leetcode.cn/problems/contains-duplicate/description/
     *
     * @param nums
     * @return
     */
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        return false;
    }


    /**
     * 216. 组合总和 III
     * https://leetcode.cn/problems/combination-sum-iii/
     *
     * @param k
     * @param n
     * @return
     */
    public List<List<Integer>> combinationSum3(int k, int n) {
        int sum = 0;
        if (n < k) {
            return Collections.emptyList();
        }
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> t = new ArrayList<>();
        combinationSum3(n, k, ans, t, 0, 1);
        return ans;
    }

    public void combinationSum3(int n, int k, List<List<Integer>> ans, List<Integer> cur, int curSum, int index) {
        if (curSum > n || cur.size() > k) {
            return;
        }
        if (cur.size() == k && curSum == n) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        for (int i = index; i <= 9; i++) {
            if (curSum + i > n) {
                return;
            }
            cur.add(i);
            curSum += i;
            combinationSum3(n, k, ans, cur, curSum, i + 1);
            cur.remove(cur.size() - 1);
            curSum -= i;
        }
    }


    public int findKthLargest(int[] nums, int k) {
        if (nums.length == 0) {
            return 0;
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int i = 0; i < nums.length; i++) {
            if (i < k) {
                queue.add(nums[i]);
            } else if (queue.peek() < nums[i]) {
                queue.poll();
                queue.add(nums[i]);
            }
        }
        return queue.peek();
    }


    public int rob2(int[] nums) {
        int length = nums.length;
        if (length == 1) {
            return nums[0];
        } else if (length == 2) {
            return Math.max(nums[0], nums[1]);
        }
        return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, length - 1));
    }

    public int robRange(int[] nums, int start, int end) {
        int rob = nums[start];
        int noRob = 0;
        for (int i = start + 1; i <= end; i++) {
            System.out.printf("%d :%d, %d\n", i, noRob, rob);
            int tempNoRob = Math.max(rob, noRob);
            rob = noRob + nums[i];
            noRob = tempNoRob;
        }
        return Math.max(rob, noRob);
    }


    public int minSubArrayLen(int target, int[] nums) {
        int ans = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target && left <= right) {
                ans = Math.min(ans, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }


    public int countPrimes(int n) {
        int ans = 0;
        int[] notPrimes = new int[n + 1];
        for (int i = 2; i < n; i++) {
            if (notPrimes[i] == 0) {
                ans++;
                if (((long) i * i) >= n) {
                    continue;
                }
                for (int j = i * i; j < n; j += i) {
                    notPrimes[j] = 1;
                }
            }
        }
        return ans;
    }

    /*
        会超时
     */
    public int countPrime2s(int n) {
        int ans = 0;
        for (int i = 2; i < n; i++) {
            if (isPrimes(i)) {
                ans++;
            }
        }
        return ans;
    }




    /**
     * 198. 打家劫舍
     * https://leetcode.cn/problems/house-robber/
     *
     * @param nums
     * @return
     */
    public int rob(int[] nums) {
        int rob = nums[0];
        int noRob = 0;
        for (int i = 1; i < nums.length; i++) {
            System.out.printf("%d :%d, %d\n", i, noRob, rob);
            int tempNoRob = Math.max(rob, noRob);
            rob = noRob + nums[i];
            noRob = tempNoRob;
        }
        return Math.max(rob, noRob);
    }


    /**
     * 191. 位1的个数
     * https://leetcode.cn/problems/number-of-1-bits/description/
     * 第一种方法，每次 n & n-1 把最低位变为0
     * 第二种方法，直观的每次判断最后一位是否为1，然后右移继续判断最后一位
     *
     * @param n
     * @return
     */
    public int hammingWeight(int n) {
        int ans = 0;
        while (n != 0) {
            n &= n - 1;
            ++ans;
        }
        return ans;
    }

    public int hammingWeight2(int n) {
        int ans = 0;
        while (n != 0) {
            ans += n & 1;
            n = n >>> 1;
        }
        return ans;
    }


    /**
     * 189. 轮转数组
     * https://leetcode.cn/problems/rotate-array/description/
     *
     * @param nums
     * @param k
     */
    public void rotate(int[] nums, int k) {
        k %= nums.length;
        if (k == 0) {
            return;
        }
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }




    /**
     * 179. 最大数
     * https://leetcode.cn/problems/largest-number/
     *
     * @param nums
     * @return
     */
    public String largestNumber(int[] nums) {
        String s = Arrays.stream(nums).mapToObj(String::valueOf).sorted((v1, v2) -> (v2 + v1).compareTo(v1 + v2)).collect(Collectors.joining());
        return s.charAt(0) == '0' ? "0" : s;
    }


    /**
     * 172. 阶乘后的零
     * 方法一：优化后5的质因数
     * 方法二：正常数学的求5的质因数方法
     * https://leetcode.cn/problems/factorial-trailing-zeroes/submissions/662331594/
     *
     * @param n
     * @return
     */
    public int trailingZeroes(int n) {
        int ans = 0;
        while (n != 0) {
            ans += n / 5;
            n = n / 5;
        }
        return ans;
    }

    public int trailingZeroes2(int n) {
        int ans = 0;
        for (int i = 5; i < n; i++) {
            for (int j = i; j % 5 == 0; j /= 5) {
                ans++;
            }
        }
        return ans;
    }


    public int majorityElement(int[] nums) {
        int cur = nums[0], count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (cur == nums[i]) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    cur = nums[i];
                    count = 1;
                }
            }
        }
        return cur;
    }

    /**
     * 163. 缺失的区间
     * https://leetcode.cn/problems/missing-ranges/
     *
     * @param nums
     * @param lower
     * @param upper
     * @return
     */
    public List<List<Integer>> findMissingRanges(int[] nums, int lower, int upper) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            ans.add(Arrays.asList(lower, upper));
            return ans;
        }
//        Arrays.sort(nums);
        if (lower < nums[0]) {
            ans.add(Arrays.asList(lower, nums[0] - 1));
        }
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] + 1 == nums[i + 1]) {
                continue;
            }
            ans.add(Arrays.asList(nums[i] + 1, nums[i + 1] - 1));
        }
        if (upper > nums[nums.length - 1]) {
            ans.add(Arrays.asList(nums[nums.length - 1] + 1, upper));
        }
        return ans;
    }


    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] > nums[r]) {
                l = mid + 1;
            } else if (nums[mid] < nums[r]) {
                r = mid;
            } else {
                r = r - 1;
            }
        }
        return nums[l];
    }


    /**
     * https://leetcode.cn/problems/find-peak-element/submissions/661522727/
     *
     * @param nums
     * @return
     */
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                //说明此时mid为上坡路，既然是上坡，那么mid肯定不是山峰，所以left=mid+1（题目要求nums[i]!=nums[i+1]，所以不可能存在“平峰”的情况）
                left = mid + 1;
            } else {
                //说明此时mid为下坡路，那么有可能自己本身就是山峰，或者在下山的过程中，所以right=mid而不能等于mid-1
                right = mid;
            }
        }
        return left;
    }


    public int maxProduct(int[] nums) {
        if (nums.length == 0) return 0;
        long ans = nums[0];
        long max = nums[0], min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            long mx = max, mn = min;
            max = Math.max(mx * nums[i], Math.max(nums[i], mn * nums[i]));
            min = Math.min(mn * nums[i], Math.min(nums[i], mx * nums[i]));
            ans = Math.max(ans, max);
        }

        return (int) ans;
    }


    /**
     * 150. 逆波兰表达式求值
     * https://leetcode.cn/problems/evaluate-reverse-polish-notation/description/
     *
     * @param tokens
     * @return
     */
    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0) {
            return 0;
        }
        LinkedList<Integer> stack = new LinkedList<>();
        for (String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    Integer b = stack.pop();
                    stack.push(stack.pop() - b);
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    b = stack.pop();
                    stack.push(stack.pop() / b);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }


    /**
     * 137. 只出现一次的数字 II
     * https://leetcode.cn/problems/single-number-ii/
     *
     * @param nums
     * @return
     */
    public int singleNumber2(int[] nums) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            // 统计对应位数为1的数量
            int total = 0;
            for (int num : nums) {
                total += (num >> i) & 1;
            }
            // 如果不是不是3的倍数，说明有额外的一个数这位是1
            if (total % 3 != 0) {
                // 当前位设置为1
                ans |= (1 << i);
            }
        }
        return ans;
    }

    public int singleNumber21(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<Integer, Integer>();
        for (int num : nums) {
            freq.compute(num, (k, v) -> v == null ? 1 : v + 1);
        }
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return 0;
    }


    /**
     * 136. 只出现一次的数字
     * https://leetcode.cn/problems/single-number/solutions/242211/zhi-chu-xian-yi-ci-de-shu-zi-by-leetcode-solution/
     *
     * @param nums
     * @return
     */
    public int singleNumber(int[] nums) {
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            ans ^= nums[i];
        }
        return ans;
    }

    /**
     * 45. 跳跃游戏 II
     * https://leetcode.cn/problems/jump-game-ii/
     *
     * @param nums
     * @return
     */
    public int jump(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                continue;
            }
            for (int j = i + 1; j <= i + nums[i] && j < n; j++) {
                dp[j] = dp[j] == 0 ? dp[i] + 1 : Math.min(dp[j], dp[i] + 1);
                if (j == n - 1) {
                    return dp[j];
                }
            }
        }
        return dp[n - 1];
    }


    /**
     * 78. 子集 (第三个解法，递归)
     * https://leetcode.cn/problems/subsets/
     *
     * @param nums
     * @return
     */
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> t = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        subsets(nums, 0);
        return ans;
    }

    public void subsets(int[] nums, int start) {
        ans.add(new ArrayList<>(t));
        for (int i = start; i < nums.length; i++) {
            t.add(nums[i]);
            subsets(nums, i + 1);
            t.remove(t.size() - 1);
        }
    }


    /**
     * 78. 子集 (第一个解法，模拟二进制)
     * https://leetcode.cn/problems/subsets/
     *
     * @param nums
     * @return
     */
    public List<List<Integer>> subsets2(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < 1 << nums.length; i++) {
            ArrayList<Integer> t = new ArrayList<>();
            for (int j = 0; j < nums.length; j++) {
                if ((1 << j & i) != 0) {
                    t.add(nums[j]);
                }
            }
            ans.add(t);
        }
        return ans;
    }


    /**
     * 78. 子集 (第二个解法)
     * https://leetcode.cn/problems/subsets/
     *
     * @param nums
     * @return
     */
    public List<List<Integer>> subsets1(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        for (int num : nums) {
            int len = ans.size();
            for (int i = 0; i < len; i++) {
                ArrayList<Integer> t = new ArrayList<>(ans.get(i));
                t.add(num);
                ans.add(t);
            }
        }
        return ans;
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        subsetsWithDup(nums, 0);
        return ans;
    }

    /**
     * 90. 子集 II （带重复元素的子集，78题不带重复元素）
     * https://leetcode.cn/problems/subsets-ii/
     *
     * @param nums
     * @param start
     */
    public void subsetsWithDup(int[] nums, int start) {
        ans.add(new ArrayList<>(t));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            t.add(nums[i]);
            subsetsWithDup(nums, i + 1);
            t.remove(t.size() - 1);
        }
    }


    /**
     * 81. 搜索旋转排序数组 II
     * https://leetcode.cn/problems/search-in-rotated-sorted-array-ii/
     *
     * @param nums
     * @param target
     * @return
     */
    public boolean search2(int[] nums, int target) {
        return search(nums, target, 0, nums.length - 1);
    }

    public boolean search(int[] nums, int target, int start, int end) {
        if (start > end) {
            return false;
        }
        int mid = start + (end - start) / 2;
        if (nums[mid] == target || nums[start] == target || nums[end] == target) {
            return true;
        }
        if (nums[start] < nums[mid]) {
            if (nums[mid] >= target && nums[start] <= target) {
                return search(nums, target, start, mid - 1);
            } else {
                return search(nums, target, mid + 1, end);
            }
        } else if (nums[end] > nums[mid]) {
            if (nums[mid] <= target && nums[end] >= target) {
                return search(nums, target, mid + 1, end);
            } else {
                return search(nums, target, start, mid - 1);
            }
        } else {
            return search(nums, target, ++start, --end);
        }
    }


    public int maxProfit22(int[] prices) {
        int ans = 0;
        int n = prices.length;
        for (int i = 1; i < n; ++i) {
            ans += Math.max(0, prices[i] - prices[i - 1]);
        }
        return ans;
    }

    public int maxProfit2(int[] prices) {
        int maxProfit = 0;
        int curProfit = prices[0];
        for (int price : prices) {
            if (price >= curProfit) {
                maxProfit += price - curProfit;
                curProfit = price;
            } else {
                curProfit = price;
            }
        }
        return maxProfit;
    }

    public int maxProfit1(int[] prices) {
        int ans = 0;
        int min = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i];
            } else {
                ans = Math.max(prices[i] - min, ans);
            }
        }
        return ans;
    }


    public int removeDuplicates2(int[] nums) {
        if (nums == null || nums.length < 1) {
            return 0;
        }
        int idex = 1;
        for (int i = 2; i < nums.length; i++) {
            if (nums[idex - 1] != nums[i]) {
                nums[++idex] = nums[i];
            }
        }
        return idex + 1;
    }


    public boolean exist(char[][] board, String word) {
        boolean[][] flag = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    flag[i][j] = true;
                    boolean f = exist(board, word, i, j, 0, flag);
                    if (f) {
                        return true;
                    }
                    flag[i][j] = false;
                }
            }
        }
        return false;
    }

    public boolean exist(char[][] board, String word, int row, int clo, int i, boolean[][] flag) {
        if (row < 0 || row >= board.length || clo < 0 || clo >= board[0].length || board[row][clo] != word.charAt(i)) {
            return false;
        }
        if (i == word.length() - 1) {
            return true;
        }
        i++;
        boolean f = false;
        if (row > 0 && !flag[row - 1][clo]) {
            flag[row - 1][clo] = true;
            f = exist(board, word, row - 1, clo, i, flag);
            flag[row - 1][clo] = false;
        }
        if (!f && row < board.length - 1 && !flag[row + 1][clo]) {
            flag[row + 1][clo] = true;
            f = exist(board, word, row + 1, clo, i, flag);
            flag[row + 1][clo] = false;
        }
        if (!f && clo > 0 && !flag[row][clo - 1]) {
            flag[row][clo - 1] = true;
            f = exist(board, word, row, clo - 1, i, flag);
            flag[row][clo - 1] = false;
        }
        if (!f && clo < board[0].length - 1 && !flag[row][clo + 1]) {
            flag[row][clo + 1] = true;
            f = exist(board, word, row, clo + 1, i, flag);
            flag[row][clo + 1] = false;
        }
        return f;
    }

    public List<List<Integer>> combine(int n, int k) {
        List<Integer> temp = new ArrayList<Integer>();
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
        // 初始化
        // 将 temp 中 [0, k - 1] 每个位置 i 设置为 i + 1，即 [0, k - 1] 存 [1, k]
        // 末尾加一位 n + 1 作为哨兵
        for (int i = 1; i <= k; ++i) {
            temp.add(i);
        }
        temp.add(n + 1);

        int j = 0;
        while (j < k) {
            ans.add(new ArrayList<Integer>(temp.subList(0, k)));
            j = 0;
            // 寻找第一个 temp[j] + 1 != temp[j + 1] 的位置 t
            // 我们需要把 [0, t - 1] 区间内的每个位置重置成 [1, t]
            while (j < k && temp.get(j) + 1 == temp.get(j + 1)) {
                temp.set(j, j + 1);
                ++j;
            }
            // j 是第一个 temp[j] + 1 != temp[j + 1] 的位置
            temp.set(j, temp.get(j) + 1);
        }
        return ans;
    }


    private List<List<Integer>> ans1 = new ArrayList<>();

    public List<List<Integer>> combine1(int n, int k) {
        getCombine(n, k, 1, new ArrayList<>());
        return ans;
    }

    public void getCombine(int n, int k, int start, List<Integer> list) {
        if (k == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        for (int i = start; i <= n - k + 1; i++) {
            list.add(i);
            getCombine(n, k - 1, i + 1, list);
            list.remove(list.size() - 1);
        }
    }


    public void sortColors(int[] nums) {
        int len = nums.length;
        if (len < 2) {
            return;
        }
        int i = 0;
        int p0 = 0, p2 = len - 1;
        while (i <= p2) {
            if (nums[i] == 0) {
                swap(nums, i++, p0++);
            } else if (nums[i] == 2) {
                swap(nums, i, p2--);
            } else {
                i++;
            }
        }
    }


    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int low = 0, high = m * n - 1;
        while (low <= high) {
            int mid = (high - low) / 2 + low;
            int x = matrix[mid / n][mid % n];
            if (x < target) {
                low = mid + 1;
            } else if (x > target) {
                high = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    public void setZeroes(int[][] matrix) {
        boolean[] fi = new boolean[matrix.length];
        boolean[] fj = new boolean[matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    fi[i] = true;
                    fj[j] = true;
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (fi[i] || fj[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }


    public int climbStairs(int n) {
        if (n < 3) return n;
        int pre1 = 1, pre2 = 2;
        for (int i = 2; i < n; i++) {
            int t = pre1 + pre2;
            pre1 = pre2;
            pre2 = t;
        }
        return pre2;
    }


    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        dp[0][0] = grid[0][0];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int cur = Integer.MAX_VALUE;
                if (i > 0) {
                    cur = dp[i - 1][j];
                }
                if (j > 0) {
                    cur = Math.min(cur, dp[i][j - 1]);
                }
                dp[i][j] = (cur == Integer.MAX_VALUE ? 0 : cur) + grid[i][j];
            }
        }
        return dp[m - 1][n - 1];
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                    continue;
                }
                if (i - 1 >= 0) {
                    dp[i][j] = dp[i - 1][j];
                }
                if (j - 1 >= 0) {
                    dp[i][j] += dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }

    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i - 1 >= 0) {
                    dp[i][j] = dp[i - 1][j];
                }
                if (j - 1 >= 0) {
                    dp[i][j] += dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }


    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int left = 0, top = 0, bottom = n - 1, right = n - 1;
        int cur = 1;
        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                matrix[top][i] = cur++;
            }
            top++;
            if (top > bottom) break;
            ;
            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = cur++;
            }
            right--;
            if (left > right) break;
            ;
            for (int i = right; i >= left; i--) {
                matrix[bottom][i] = cur++;
            }
            bottom--;
            if (top > bottom) break;
            ;
            for (int i = bottom; i >= top; i--) {
                matrix[i][left] = cur++;
            }
            left++;
        }
        return matrix;
    }


    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        int left = 0, top = 0, bottom = matrix.length - 1, right = matrix[0].length - 1;
        while (left <= right && top <= bottom) {
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }
            top++;
            if (top > bottom) break;
            ;
            for (int i = top; i <= bottom; i++) {
                ans.add(matrix[i][right]);
            }
            right--;
            if (left > right) break;
            ;
            for (int i = right; i >= left; i--) {
                ans.add(matrix[bottom][i]);
            }
            bottom--;
            if (top > bottom) break;
            ;
            for (int i = bottom; i >= top; i--) {
                ans.add(matrix[i][left]);
            }
            left++;
        }
        return ans;
    }

    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> ans = new ArrayList<>();
        if (intervals == null || intervals.length == 0) {
            ans.add(newInterval);
            return ans.toArray(new int[ans.size()][]);
        }
        ans.add(intervals[0]);
        boolean flag = true;
        for (int i = 1; i < intervals.length; i++) {
            int[] interval = intervals[i];
            int[] cur = ans.get(ans.size() - 1);
            if (flag) {
                if (cur[0] > newInterval[1]) {
                    ans.remove(ans.size() - 1);
                    ans.add(newInterval);
                    ans.add(cur);
                    flag = false;
                } else if (cur[1] >= newInterval[0]) {
                    cur[1] = Math.max(newInterval[1], cur[1]);
                    cur[0] = Math.min(newInterval[0], cur[0]);
                    flag = false;

                }
            }
            if (cur[1] >= interval[0]) {
                cur[1] = Math.max(interval[1], cur[1]);
            } else {
                ans.add(interval);
            }
        }
        if (flag) {
            int[] cur = ans.get(ans.size() - 1);
            if (cur[0] > newInterval[1]) {
                ans.remove(ans.size() - 1);
                ans.add(newInterval);
                ans.add(cur);
            } else if (cur[1] >= newInterval[0]) {
                cur[1] = Math.max(newInterval[1], cur[1]);
                cur[0] = Math.min(newInterval[0], cur[0]);
            } else {
                ans.add(newInterval);
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }

    public boolean canJump(int[] nums) {
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (max < i) {
                return false;
            }
            max = Math.max(max, nums[i] + i);
            if (max >= nums.length - 1) {
                return true;
            }
        }
        return false;
    }

    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int num : nums) {
            sum += num;
            if (sum > max) {
                max = sum;
            }
            if (sum <= 0) {
                sum = 0;
            }
        }
        return max;
    }

    public double myPow(double x, int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
        long n1 = n;
        if (n1 < 0) {
            n1 = -n1;
        }
        double ans;
        if (n1 == 1) {
            return n > 0 ? x : 1 / x;
        } else if (n1 == 2) {
            return n > 0 ? x * x : 1 / (x * x);
        } else {
            ans = myPow(x, (int) (n1 >> 1));
            ans = (n1 % 2 == 0 ? 1 : x) * ans * ans;
            return n > 0 ? ans : 1 / ans;
        }
    }


    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }


    boolean[] used = null;

    public List<List<Integer>> permuteUnique(int[] nums) {
        used = new boolean[nums.length];
        List<List<Integer>> ans = new ArrayList<>();
        if (nums.length == 0) return ans;
        Arrays.sort(nums);
        permuteUnique(nums, ans, new ArrayList<>());
        return ans;
    }

    public void permuteUnique(int[] nums, List<List<Integer>> ans, List<Integer> cur) {
        if (cur.size() == nums.length) {
            ans.add(new ArrayList<>(cur));
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) {
                continue;
            }
            used[i] = true;
            cur.add(nums[i]);
            permuteUnique(nums, ans, cur);
            cur.remove(cur.size() - 1);
            used[i] = false;
        }
    }


    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums.length == 0) return ans;
        permute(nums, ans, new ArrayList<>());
        return ans;
    }

    public void permute(int[] nums, List<List<Integer>> ans, List<Integer> cur) {
        if (cur.size() == nums.length) {
            ans.add(new ArrayList<>(cur));
        }
        for (int i = 0; i < nums.length; i++) {
            if (!cur.contains(nums[i])) {
                cur.add(nums[i]);
                permute(nums, ans, cur);
                cur.remove(cur.size() - 1);
            }
        }
    }


    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        String sum = "0";
        for (int i = num1.length() - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            int nn1 = num1.length() - 1 - i;
            for (int j = num2.length() - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                int nn2 = num2.length() - 1 - j;
                d2 = d1 * d2;
                StringBuilder sb = new StringBuilder().append(d2);
                for (int i1 = 0; i1 < nn1 + nn2; i1++) {
                    sb.append('0');
                }
                sum = addStrings(sum, sb.toString());
            }
        }
        return sum;
    }

    public String addStrings(String num1, String num2) {
        if (num1 == null || num1.isEmpty()) {
            return num2;
        }
        if (num2 == null || num2.isEmpty()) {
            return num1;
        }
        int length = Math.max(num1.length(), num2.length());
        StringBuilder sb = new StringBuilder(length + 1);
        StringBuilder n1 = new StringBuilder(num1).reverse();
        StringBuilder n2 = new StringBuilder(num2).reverse();
        int carry = 0, i = 0;
        while (i < length) {
            int d1 = num1.length() - 1 >= i ? n1.charAt(i) - '0' : 0;
            int d2 = num2.length() - 1 >= i ? n2.charAt(i) - '0' : 0;
            d1 = d1 + d2 + carry;
            if (d1 >= 10) {
                carry = 1;
                d1 -= 10;
            } else {
                carry = 0;
            }
            sb.append(d1);
            i++;
        }
        if (carry == 1) {
            sb.append('1');
        }
        return sb.reverse().toString();
    }


    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] <= 0) {
                nums[i] = n + 1;
            }
        }
        for (int i = 0; i < n; ++i) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);
            }
        }
        for (int i = 0; i < n; ++i) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }

    Set<String> set = new HashSet<>();
    HashMap<Integer, Integer> can = new HashMap<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        for (int i = 0; i < candidates.length; i++) {
            can.put(candidates[i], can.getOrDefault(candidates[i], 0) + 1);
        }
        List<List<Integer>> ans = new ArrayList<>();
        combinationSum2(candidates, target, ans, new ArrayList<>(), 0);
        return ans;
    }

    public void combinationSum2(int[] candidates, int target, List<List<Integer>> ans, List<Integer> cur, int index) {
        if (index >= candidates.length) {
            return;
        }
        if (target == 0 && !cur.isEmpty()) {
            ArrayList<Integer> list = new ArrayList<>(cur.stream().sorted().collect(Collectors.toList()));
            String j = list.stream().map(v -> "" + v).collect(Collectors.joining(","));
            if (!set.contains(j)) {
                ans.add(list);
                set.add(j);
            }
            return;
        }
        for (Map.Entry<Integer, Integer> integerIntegerEntry : can.entrySet()) {
            int key = integerIntegerEntry.getKey();
            int value = integerIntegerEntry.getValue();
            if (value > 0 && target - key >= 0) {
                cur.add(key);
                can.put(key, value - 1);
                combinationSum2(candidates, target - key, ans, cur, 0);
                cur.remove(cur.size() - 1);
                can.put(key, value);
            }
        }
    }


    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        combinationSum(candidates, target, ans, new ArrayList<>(), 0);
        return ans;
    }

    public void combinationSum(int[] candidates, int target, List<List<Integer>> ans, List<Integer> cur, int index) {
        if (index >= candidates.length) {
            return;
        }
        if (target == 0 && !cur.isEmpty()) {
            ans.add(new ArrayList<>(cur));
            return;
        }
        combinationSum(candidates, target, ans, cur, index + 1);
        if (target - candidates[index] >= 0) {
            cur.add(candidates[index]);
            combinationSum(candidates, target - candidates[index], ans, cur, index);
            cur.remove(cur.size() - 1);
        }
    }


    public int search(int[] nums, int target) {
        if (nums.length == 0) {
            return -1;
        }
        int l = 0, r = nums.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[l] <= nums[mid]) {
                if (nums[l] <= target && target <= nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (nums[mid] <= target && target <= nums[nums.length - 1]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }

    public int removeDuplicates(int[] nums) {
        int cur = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[cur] == nums[i]) {
                continue;
            }
            nums[++cur] = nums[i];
        }
        return cur + 1;
    }

    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n = nums.length;
        int best = 10000000;

        // 枚举 a
        for (int i = 0; i < n; ++i) {
            // 保证和上一次枚举的元素不相等
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            // 使用双指针枚举 b 和 c
            int j = i + 1, k = n - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                // 如果和为 target 直接返回答案
                if (sum == target) {
                    return target;
                }
                // 根据差值的绝对值来更新答案
                if (Math.abs(sum - target) < Math.abs(best - target)) {
                    best = sum;
                }
                if (sum > target) {
                    // 如果和大于 target，移动 c 对应的指针
                    int k0 = k - 1;
                    // 移动到下一个不相等的元素
                    while (j < k0 && nums[k0] == nums[k]) {
                        --k0;
                    }
                    k = k0;
                } else {
                    // 如果和小于 target，移动 b 对应的指针
                    int j0 = j + 1;
                    // 移动到下一个不相等的元素
                    while (j0 < k && nums[j0] == nums[j]) {
                        ++j0;
                    }
                    j = j0;
                }
            }
        }
        return best;
    }


    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int first = 0; first < nums.length; first++) {
            if (first > 0 && nums[first] == nums[first - 1]) {
                continue;
            }
            int third = nums.length - 1;
            int target = -nums[first];
            for (int serond = first + 1; serond < nums.length; serond++) {
                if (serond > first + 1 && nums[serond] == nums[serond - 1]) {
                    continue;
                }
                while (serond < third && nums[serond] + nums[third] > target) {
                    third--;
                }
                if (serond == third) {
                    break;
                }
                if (nums[serond] + nums[third] == target) {
                    List<Integer> integers = new ArrayList<>();
                    integers.add(nums[first]);
                    integers.add(nums[serond]);
                    integers.add(nums[third]);
                    result.add(integers);
                }
            }
        }
        return result;
    }


    public int candy(int[] ratings) {
        if (ratings.length < 2) {
            return ratings.length;
        }
        int re = 0, pre = 1;
        for (int i = 0; i < ratings.length - 1; i++) {
            if (ratings[i] > ratings[i + 1]) {
                pre++;
            } else if (pre > 1) {
                pre = 1;
            }
            re += pre;
        }
        if (ratings[ratings.length - 1] > ratings[ratings.length - 2]) {
            pre += 1;
        } else {
            pre = 1;
        }
        re += pre;
        return re;
    }

    /**
     * 加油站
     * https://leetcode.cn/problems/gas-station/
     *
     * @param gas  [1,4,1,2,6]
     * @param cost [1,1,6,4,2]
     * @return 3
     */
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int idx = -1;
        for (int i = 0, sum = 0; i < gas.length; i++) {
            total += gas[i] - cost[i];
            sum += gas[i] - cost[i];
            if (sum < 0) {
                idx = i;
                sum = 0;
            }
        }
        return total >= 0 ? idx + 1 : -1;
    }

    public int canCompleteCircuit1(int[] gas, int[] cost) {
        int n = gas.length;
        for (int i = 0; i < n; i++) {
            if (gas[i] < cost[i] || gas[i] == 0) {
                continue;
            }
            int remaining = gas[i] - cost[i];
            int j = i;
            for (j = i + 1; j < i + n; j++) {
                remaining = remaining + gas[j % n] - cost[j % n];
                if (remaining < 0) {
                    break;
                }
            }
            if (j == i + n) {
                return i;
            }
            i = j;
        }
        return -1;
    }


    public int[] plusOne(int[] digits) {
        int flag = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            if (flag == 0) {
                break;
            }
            int t = (digits[i] + flag);
            flag = t / 10;
            digits[i] = t % 10;
        }
        int[] re;
        if (flag == 0) {
            re = digits;
        } else {
            re = Arrays.copyOf(digits, digits.length + 1);
            re[0] = flag;
        }
        return re;
    }

    /**
     * 旋转图像
     * https://leetcode.cn/problems/rotate-image/
     *
     * @param matrix
     */
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // 水平翻转
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - 1 - i][j];
                matrix[n - 1 - i][j] = temp;
            }
        }
        // 对角线
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    public void rotate2(int[][] matrix) {
        rotate(matrix, 0, matrix.length - 1);
    }

    public void rotate(int[][] matrix, int start, int end) {
        while (start < end) {
            for (int i = 0; i < end - start; i++) {
                int t = matrix[start][start + i];
                matrix[start][start + i] = matrix[end - i][start];
                matrix[end - i][start] = matrix[end][end - i];
                matrix[end][end - i] = matrix[start + i][end];
                matrix[start + i][end] = t;
            }
            start++;
            end--;
        }
    }


    /**
     * 42. 接雨水
     * https://leetcode.cn/problems/trapping-rain-water/
     *
     * @param height
     * @return
     */
    public int trap(int[] height) {
        LinkedList<Integer> stack = new LinkedList<>();
        int re = 0;
        int max = 0;
        for (int i = 1; i < height.length; i++) {
            if (height[i] > height[max]) {
                max = i;
            }
        }
        for (int i = 0, left = 0; i < max; i++) {
            if (height[i] >= left) {
                left = height[i];
            } else {
                re += left - height[i];
            }
        }
        for (int j = height.length - 1, right = 0; j > max; j--) {
            if (height[j] > right) {
                right = height[j];
            } else {
                re += right - height[j];
            }
        }
        return re;
    }

    public int trap2(int[] height) {
        LinkedList<Integer> stack = new LinkedList<>();
        int re = 0;
        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int top = stack.pop();
                if (stack.isEmpty()) {
                    break;
                }
                int left = stack.peek();
                int currW = i - left - 1;
                int curH = Math.min(height[left], height[i]) - height[top];
                re += currW * curH;
            }
            stack.push(i);
        }
        return re;
    }


    /**
     * 36. 有效的数独
     * https://leetcode.cn/problems/valid-sudoku/
     *
     * @param board
     * @return
     */
    public boolean isValidSudoku(char[][] board) {
        int[][] rows = new int[9][9];
        int[][] cols = new int[9][9];
        int[][][] box = new int[3][3][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c != '.') {
                    int idx = c - '0' - 1;
                    rows[i][idx]++;
                    cols[j][idx]++;
                    box[i / 3][j / 3][idx]++;
                    if (rows[i][idx] > 1 || cols[j][idx] > 1 || box[i / 3][j / 3][idx] > 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }


    public void reverse(int[] nums, int start) {
        int left = start, right = nums.length - 1;
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        for (; i >= 0 && nums[i] >= nums[i + 1]; i--) {
        }
        if (i >= 0) {
            int j = nums.length - 1;
            for (; j >= 0 && nums[i] >= nums[j]; j--) {
            }
            swap(nums, i, j);
        }
        reverse(nums, i + 1);
    }

    public int removeElement(int[] nums, int val) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[index++] = nums[i];
            }
        }
        return index;
    }

    public int[] twoSum(int[] nums, int target) {
        int[] re = new int[2];
        Map<Integer, Integer> map = new HashMap<>((int) (nums.length / 0.75 + 1));
        for (int i = 0; i < nums.length; i++) {
            Integer t = map.get(target - nums[i]);
            if (t != null) {
                re[0] = t;
                re[1] = i;
                break;
            }
            map.put(nums[i], i);
        }
        return re;
    }

    public int longestConsecutive(int[] nums) {
        Set<Integer> map = new HashSet<>((int) (nums.length / 0.75 + 1));
        for (int i = 0; i < nums.length; i++) {
            map.add(nums[i]);
        }
        int re = 0;
        for (int num : nums) {
            if (map.contains(num - 1)) {
                continue;
            }
            int tmax = 1;
            int cur = num;
            while (map.contains(++cur)) {
                tmax++;
            }
            re = Math.max(re, tmax);
        }
        return re;
    }

    /**
     * 一共有 m+n−1 条对角线. 设对角线从上到下的编号为 i∈[0,m+n−2]
     * 当 i 为偶数时，则第 i 条对角线的走向是从下往上遍历:每次行索引减 1，列索引加 1
     * 当 i<m 时，则此时对角线遍历的起点位置为 (i,0)；
     * 当 i≥m 时，则此时对角线遍历的起点位置为 (m−1,i−m+1)；
     * 当 i 为奇数时，则第 i 条对角线的走向是从上往下遍历:每次行索引加 1，列索引减 1
     * 当 i<n 时，则此时对角线遍历的起点位置为 (0,i)；
     * 当 i≥n 时，则此时对角线遍历的起点位置为 (i−n+1,n−1)；
     * @param mat mat
     * @return ans
     */
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] ans = new int[n * m];
        int idx = 0;
        for (int i = 0; i < m +n -1; i++) {
            if ((i & 1) == 0) {
                int x = i < m ? i : m -1;
                int y = i < m ? 0 : i - m + 1;
                while (x >= 0 && y < n) {
                    ans[idx++] = mat[x--][y++];
                }
            } else {
                int x = i < n ? 0 : i - n  + 1;
                int y = i <n ? i : n - 1;
                while (x < m && y >= 0) {
                    ans[idx++] = mat[x++][y--];
                }
            }
        }
        return ans;
    }

    public int[] findDiagonalOrder2(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] re = new int[n * m];
        int index = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j <= i; j++) {
                if ((i & 1) == 1) {
                    re[index++] = mat[j][i - j];
                } else {
                    re[index++] = mat[i - j][j];
                }
            }
        }
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                if ((i & 1) == 1) {
                    re[index++] = mat[m - 1 - i + j][n - j - 1];

                } else {
                    re[index++] = mat[n - 1 - j][m - j - 1];
                }
            }
        }
        return re;
    }
}

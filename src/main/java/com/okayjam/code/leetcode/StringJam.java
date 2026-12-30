package com.okayjam.code.leetcode;

import java.util.*;
import java.util.stream.Collectors;

public class StringJam {

    public static void main(String[] args) {
//        System.out.println(new StringJam().convert("PAYPALISHIRING", 4));
//        System.out.println(new StringJam().reverse(1534236469));
//        System.out.println(new StringJam().myAtoi("-91283472332"));
//        System.out.println(new StringJam().myAtoi("+1"));
//        System.out.println(new StringJam().myAtoi("+-12"));
//        System.out.println(new StringJam().myAtoi("     +004500"));
//        System.out.println(new StringJam().myAtoi("20000000000000000000"));
//        System.out.println(new StringJam().isPalindrome(12321));
//        System.out.println(new StringJam().maxArea(new int[]{1,2,3,1000,9}));
//        System.out.println(new StringJam().intToRoman(58));
//        System.out.println(new StringJam().letterCombinations("273"));
//        System.out.println(new StringJam().isValid("()[]{}"));
//        System.out.println(new StringJam().lengthOfLastWord("a bb ccc"));
//        System.out.println(new StringJam().simplifyPath("/../"));
//        System.out.println(new StringJam().minDistance("horse", "ros"));
//        System.out.println(new StringJam().numDecodings("12"));
//        System.out.println(new StringJam().restoreIpAddresses("101023"));
//        System.out.println(new StringJam().isInterleave("aabcc", "dbbca", "aadbbbaccc"));
//        System.out.println(new StringJam().isPalindrome1("A man, a plan, a canal: Panama"));
//        System.out.println(new StringJam().partition("bb"));
//        System.out.println(new StringJam().reverseWords("   a good   example  "));
//        System.out.println(new StringJam().lengthOfLongestSubstringTwoDistinct("ccaabbb"));
//        System.out.println(new StringJam().compareVersion("1.2", "1.10"));
//        System.out.println(new StringJam().fractionToDecimal(-1, -2147483648
//        System.out.println(new StringJam().findRepeatedDnaSequences("AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"));
//        System.out.println(new StringJam().reverseBits(43261596));
//        System.out.println(new StringJam().isHappy(19));
//        System.out.println(new StringJam().calculate(" 3+5 / 2 "));
//        System.out.println(new StringJam().diffWaysToCompute("10+5"));
//        System.out.println(new StringJam().isAnagram("anagram", "nagaram"));
//        System.out.println(new StringJam().isStrobogrammatic("2"));
//        System.out.println(new StringJam().getFactors(12));
//        System.out.println(new StringJam().wordPatternMatch("abab", "redblueredblue"));
//          System.out.println(new StringJam().isAdditiveNumber("011112"));
//          System.out.println(new StringJam().isAdditiveNumber("12012122436"));
//          System.out.println(new StringJam().lengthLongestPath("a.txt"));
//          System.out.println(new StringJam().decodeString("3[a2[c]]"));
//          System.out.println(new StringJam().repeatedSubstringPattern("babbabbabbabbab"));
//          System.out.println(new StringJam().validIPAddress("2001:0db8:85a3:0:0:8A2E:0370:7334:"));
//          System.out.println(new StringJam().longestWord(new String[]{"w","wo", "wor", "worl", "world"}));
          System.out.println(new StringJam().findReplaceString("jjievdtjfb", new int[]{4,6,1}, new String[]{"md","tjgb","jf"}, new String[]{"foe","oov","e"}));

    }

    public void reverse(char[] nums, int s, int e) {
        while (s < e) {
            swap(nums, s, e);
            s++;
            e--;
        }
    }

    public void swap(char[] s, int i, int j) {
        char temp = s[i];
        s[i] = s[j];
        s[j] = temp;
    }

    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null; // 节点到达词根结尾时直接存储完整词根
    }

    /**
     * 833. 字符串中的查找与替换
     * @param s s
     * @param indices i
     * @param sources s
     * @param targets t
     * @return ans
     */
    public String findReplaceString(String s, int[] indices, String[] sources, String[] targets) {
        int n = s.length();
        // 映射数组：replaceIdx[pos] 存储“在原串下标 pos 处生效的操作编号 i”
        int[] replaceIdx = new int[n];
        // 初始化为 -1，表示该位置默认不执行替换
        Arrays.fill(replaceIdx, -1);

        // 第一步：预处理所有操作，只记录真正匹配成功的
        for (int i = 0; i < indices.length; i++) {
            int pos = indices[i];
            // 检查原串 s 从 pos 开始是否恰好匹配 sources[i]
            // 注：startsWith 自带越界判断，超出 s 长度时会安全返回 false
            if (s.startsWith(sources[i], pos)) {
                // 只有匹配成功才写入；同一 pos 有多条操作时，失败的不会覆盖成功的
                // 题目保证生效的替换互不重叠，因此同一 pos 最多只有一条有效匹配
                replaceIdx[pos] = i;
            }
        }

        // 第二步：从左到右扫描原串，按映射结果拼接最终字符串
        StringBuilder sb = new StringBuilder();
        // 不在 for 头部统一写 i++，因为替换后需要一次跳过整个 sources[idx] 的长度
        for (int i = 0; i < n; ) {
            if (replaceIdx[i] != -1) {
                // 命中替换：追加目标串，指针直接跳过被替换掉的原串子串
                int idx = replaceIdx[i];
                sb.append(targets[idx]);
                i += sources[idx].length();
            } else {
                // 未命中替换：原样保留当前字符，指针后移 1 位
                sb.append(s.charAt(i));
                i++;
            }
        }

        return sb.toString();
    }

    /**
     * 831. 隐藏个人信息
     * @param s s
     * @return ans
     */
    public String maskPII(String s) {
        final String[] COUNTRY = {"", "+*-", "+**-", "+***-"};
        int at = s.indexOf('@');
        if (at > 0) {
            s = s.toLowerCase();
            // 首字符 + 5 个 '*' + 名字最后一个字符及后续域名
            return s.charAt(0) + "*****" + s.substring(at - 1);
        }

        // 只提取数字（题目保证总共有 10~13 位数字）
        char[] digits = new char[13];
        int len = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                digits[len++] = c;
            }
        }
        return COUNTRY[len - 10] + "***-***-" + new String(digits, len - 4, 4);
    }
    /**
     * 830. 较大分组的位置
     * @param s s
     * @return ans
     */
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = s.length(), start = 0;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) != s.charAt(start)) {
                if (i - start >= 3) {
                    ans.add(Arrays.asList(start, i - 1));
                }
                start = i;
            }
        }
        if (n - start >= 3) {
            ans.add(Arrays.asList(start, n - 1));
        }
        return ans;
    }

    /**
     * 824. 山羊拉丁文
     * @param sentence sentence
     * @return ans
     */
    public String toGoatLatin(String sentence) {
        int n = sentence.length();
        StringBuilder sb = new StringBuilder(n * 2);
        int i = 0;
        int wordIdx = 1;

        while (i < n) {
            // 双指针定位当前单词区间 [i, j)
            int j = i;
            while (j < n && sentence.charAt(j) != ' ') {j++;}

            // 从第 2 个单词开始，先补一个空格
            if (wordIdx > 1) {sb.append(' ');}

            char first = sentence.charAt(i);
            // 也可以换成 switch 判断，常数时间更低
            if ("aeiouAEIOU".indexOf(first) != -1) {
                sb.append(sentence, i, j);
            } else {
                // 单词长度为 1 时，i + 1 == j，append 空区间同样安全
                sb.append(sentence, i + 1, j).append(first);
            }
            sb.append("ma").append("a".repeat(wordIdx++));
            i = j + 1; // 跳过单个空格
        }
        return sb.toString();
    }


    /**
     * 821. 字符的最短距离
     * @param s s
     * @param c c
     * @return ans
     */
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        int  prev = 2*n;
        for (int i = 0; i < n; i++) {
            // 以前一个c基准计算距离
            ans[i] = Math.abs(i - prev);
            if (s.charAt(i) == c) {
                // 重新以新基准i计算距离
                for (int j = i; j >= 0; j--) {
                    int dis = Math.abs(j - i);
                    if(dis < ans[j]) {
                        ans[j] = dis;
                    } else {
                        // 如果计算出来的距离更大，说明使用前面的c计算距离更好，没必要计算下去
                        break;
                    }
                }
                prev = i;
            }
        }
        return ans;
    }

    /**
     * 820. 单词的压缩编码
     * @param words words
     * @return ans
     */
    public int minimumLengthEncoding(String[] words) {
        // 先按长度降序排列：长单词先占路径
        Arrays.sort(words, (a, b) -> b.length() - a.length());

        TrieNode root = new TrieNode();
        int ans = 0;
        for (String word : words) {
            TrieNode cur = root;
            boolean isNew = false;
            for (int i = word.length() - 1; i >= 0; i--) {
                int idx = word.charAt(i) - 'a';
                if (cur.children[idx] == null) {
                    cur.children[idx] = new TrieNode();
                    isNew = true;
                }
                cur = cur.children[idx];
            }
            if (isNew) {
                ans += word.length() + 1;
            }
        }
        return ans;
    }

    /**
     * 820. 单词的压缩编码
     * @param words words
     * @return ans
     */
    public int minimumLengthEncoding2(String[] words) {
        TrieNode dic = new TrieNode();
        for (String word : words) {
            TrieNode cur = dic;
            for (int i = word.length() -1; i >= 0; i--) {
                int idx = word.charAt(i) - 'a';
                if (cur.children[idx] == null) {
                    cur.children[idx] = new TrieNode();
                }
                cur = cur.children[idx];
            }
            cur.word = word;
        }
        return minimumLengthEncodingDfs(dic);
    }

    private int minimumLengthEncodingDfs(TrieNode node) {
        boolean isLeaf = true;
        int total = 0;
        for (TrieNode child : node.children) {
            if (child != null) {
                isLeaf = false;
                total += minimumLengthEncodingDfs(child);
            }
        }
        // 没有任何子节点，说明是叶子节点：贡献“单词长度 + '#'”
        if (isLeaf) {
            return node.word.length() + 1;
        }
        return total;
    }

    /**
     * 819. 最常见的单词
     * @param paragraph p
     * @param banned b
     * @return ans
     */
    public String mostCommonWord(String paragraph, String[] banned) {
        // 预留容量避免扩容，用 addAll 省去 Arrays.asList 包装
        Set<String> bannedSet = new HashSet<>(banned.length * 2);
        Collections.addAll(bannedSet, banned);

        Map<String, Integer> freq = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        String ans = "";
        int max = 0, n = paragraph.length();

        for (int i = 0; i <= n; i++) {
            // i == n 时补空格触发末词结算
            // | 32 (0x20 = 'a' - 'A')：A-Z 转小写，a-z 不变，其他字符不会误落入 'a'..'z'
            char c = i < n ? (char) (paragraph.charAt(i) | 32) : ' ';
            if (c >= 'a' && c <= 'z') {
                sb.append(c);
            } else if (sb.length() > 0) {
                // 仅缓冲非空时结算，自动跳过连续标点或空格
                String word = sb.toString();
                sb.setLength(0); // 在 continue 前清空，防止状态残留
                if (bannedSet.contains(word)) continue;

                int count = freq.merge(word, 1, Integer::sum);
                if (count > max) {
                    max = count;
                    ans = word;
                }
            }
        }
        return ans;
    }

    /**
     * 816. 模糊坐标
     * @param s s
     * @return ans
     */
    public List<String> ambiguousCoordinates(String s) {
        List<String> ans = new ArrayList<>();
        // 1. 去掉首尾的 '(' 和 ')'，只保留中间的数字串
        String digits = s.substring(1, s.length() - 1);
        int n = digits.length();

        // 2. 枚举逗号位置 i，把 digits 切成非空的 left 和 right
        for (int i = 1; i < n; i++) {
            List<String> leftList = getValidNumbers(digits.substring(0, i));
            // 剪枝：如果左边没有合法表示，直接跳过
            if (leftList.isEmpty()) {
                continue;
            }
            List<String> rightList = getValidNumbers(digits.substring(i));

            // 3. 把左右两边的合法数字两两组合（注意逗号后有一个空格）
            for (String left : leftList) {
                for (String right : rightList) {
                    ans.add("(" + left + ", " + right + ")");
                }
            }
        }
        return ans;
    }

    // 返回数字串 part 添加 0 个或 1 个小数点后的所有合法表示
    private List<String> getValidNumbers(String part) {
        List<String> res = new ArrayList<>();

        // 情况一：不加小数点（当作整数）
        // 长度为 1（如 "0"），或者开头不是 '0'（如 "10"）才合法
        if (part.length() == 1 || part.charAt(0) != '0') {
            res.add(part);
        }
        // 情况二：加一个小数点（枚举插在每两个相邻字符之间）
        for (int pos = 1; pos < part.length(); pos++) {
            String intPart = part.substring(0, pos);
            String decPart = part.substring(pos);
            // 整数部分看开头：不能有多余的前导零
            boolean intValid = (intPart.length() == 1 || intPart.charAt(0) != '0');
            // 小数部分看末尾：不能有多余的尾随零
            boolean decValid = (decPart.charAt(decPart.length() - 1) != '0');

            if (intValid && decValid) {
                res.add(intPart + "." + decPart);
            }
        }
        return res;
    }

    /**
     * 811. 子域名访问计数
     * @param cpdomains domains
     * @return ans
     */
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> map1 = new HashMap<>();
        for (String cpdomain : cpdomains) {
            int rep , pre = cpdomain.indexOf(" ");
            rep = Integer.parseInt(cpdomain.substring(0, pre));
            for (int i = cpdomain.length() - 1; i >= pre; i--) {
                if (cpdomain.charAt(i) == ' ' || cpdomain.charAt(i) == '.') {
                    map1.merge(cpdomain.substring(i + 1), rep, Integer::sum);
                }
            }
        }
        return map1.entrySet().stream().map(v -> v.getValue() + " " + v.getKey()).collect(Collectors.toList());
    }


    /**
     * 809. 情感丰富的文字
     * @param s s
     * @param words w
     * @return ans
     */
    public int expressiveWords(String s, String[] words) {
        int ans = 0;
        for (String word : words) {
            if (expressiveWordsCheck(s, word)) {
                ans++;
            }
        }
        return ans;
    }

    private boolean expressiveWordsCheck(String s, String word) {
        int i = 0, j = 0;
        int n = s.length(), m = word.length();
        while (i < n && j < m) {
            if (s.charAt(i) != word.charAt(j)) {
                return false;
            }
            char ch = s.charAt(i);
            int cntS = 0; //统计 s 中当前连续相同字符的长度
            while (i < n && s.charAt(i) == ch) {
                cntS++;
                i++;
            }
            int cntW = 0; //统计 word 中当前连续相同字符的长度
            while (j < m && word.charAt(j) == ch) {
                cntW++;
                j++;
            }
            // 无法缩短字符，且需要扩张时目标长度必须达到 3 或以上
            if (cntS < cntW || (cntS != cntW && cntS < 3)) {
                return false;
            }
        }
        return i == n && j == m;
    }

    /**
     * 806. 写字符串需要的行数
     * @param widths w
     * @param s s
     * @return ans
     */
    public int[] numberOfLines(int[] widths, String s) {
        int lines = 1;
        int curWidth = 0;
        int maxWidth = 100;
        for (int i = 0, n = s.length(); i < n; i++) {
            curWidth += widths[s.charAt(i) - 'a'];
            if (curWidth > maxWidth) {
                lines++;
                curWidth = widths[s.charAt(i) - 'a'];
            }
        }
        return new int[]{lines, curWidth};
    }

    /**
     * 804. 唯一摩尔斯密码词
     * @param words words
     * @return ans
     */
    public int uniqueMorseRepresentations(String[] words) {
        String[] morse = new String[] {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--"
                ,"-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        Set<String> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                sb.append(morse[c - 'a']);
            }
            set.add(sb.toString());
            sb.setLength(0);
        }
        return set.size();
    }

    /**
     * 796. 旋转字符串
     * @param s s
     * @param goal goal
     * @return ans
     */
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    /**
     * 792. 匹配子序列的单词数
     * @param s s
     * @param words words
     * @return ans
     */
    public int numMatchingSubseq(String s, String[] words) {
        // 26 个字母桶，存储 int[]{wordIdx, charIdx}
        // wordIdx: 单词在 words 中的下标；charIdx: 当前等待匹配的字符位置
        @SuppressWarnings("unchecked")
        Deque<int[]>[] buckets = new ArrayDeque[26];
        for (int i = 0; i < 26; i++) {
            buckets[i] = new ArrayDeque<>();
        }

        // 1. 初始化：按每个单词的首字母放入对应桶中
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                buckets[words[i].charAt(0) - 'a'].offer(new int[]{i, 0});
            }
        }

        int count = 0;

        // 2. 单次遍历主串 s，同步推进所有等待当前字符的单词状态
        for (int i = 0; i < s.length(); i++) {
            Deque<int[]> bucket = buckets[s.charAt(i) - 'a'];
            // 必须先固定当前轮次的队列长度，防止同字符连续匹配（如 "aa" 遇到 'a' 时被推进两次）
            int size = bucket.size();

            for (int k = 0; k < size; k++) {
                int[] state = bucket.poll();
                int wordIdx = state[0];
                int nextCharIdx = state[1] + 1;

                if (nextCharIdx == words[wordIdx].length()) {
                    // 该单词所有字符均已匹配完成
                    count++;
                } else {
                    // 更新指针，转入下一个目标字符对应的桶
                    state[1] = nextCharIdx;
                    char nextChar = words[wordIdx].charAt(nextCharIdx);
                    buckets[nextChar - 'a'].offer(state);
                }
            }
        }
        return count;
    }

    /**
     * 791. 自定义字符串排序
     * @param order order
     * @param s s
     * @return ans
     */
    public String customSortString(String order, String s) {
        int[] maps = new int[26];
        for (int i = 0; i < s.length(); i++) {
            maps[s.charAt(i) - 'a']++;
        }
        StringBuilder sb =  new StringBuilder(s.length());
        for (char c : order.toCharArray()) {
            if (maps[c - 'a'] != 0) {
                sb.append(String.valueOf(c).repeat( maps[c - 'a']));
                maps[c - 'a'] = 0;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (maps[i] != 0) {
                sb.append(String.valueOf((char) ('a' + i)).repeat( maps[i]));
            }
        }
        return sb.toString();
    }

    /**
     * 784. 字母大小写全排列
     * @param s s
     * @return ans
     */
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        letterCasePermutationDfs(ans, s.toCharArray(), 0);
        return ans;
    }

    public void letterCasePermutationDfs(List<String> ans, char[] chars, int idx) {
        // 走完所有字符，收集当前完整结果
        if (idx == chars.length) {
            ans.add(new String(chars));
            return;
        }
        // 分支 1：当前字符保持原样（数字和字母都要走这一步）
        letterCasePermutationDfs(ans, chars, idx + 1);
        // 分支 2：如果是字母，额外走一条“翻转大小写”的分支
        if (Character.isLetter(chars[idx])) {
            // ASCII 码表中，同一字母的大小写正好相差 32（即 $2^5$），在二进制中只表现为第 5 位（从右往左数，第 0 位起）不同；
            // 而按位异或 ^ 32 的效果就是只翻转这一位，其余位原封不动
            chars[idx] ^= 32; // ASCII 中大小写字母差 32，异或 32 可直接互转
            letterCasePermutationDfs(ans, chars, idx + 1);
            chars[idx] ^= 32; // 回溯：恢复现场
        }
    }

    /**
     * 777. 在 LR 字符串中交换相邻字符
     * @param start s
     * @param result r
     * @return ans
     */
    public boolean canTransform(String start, String result) {
        int n = start.length();
        int i = 0, j = 0;

        while (i < n || j < n) {
            // 跳过 start 中的 'X'
            while (i < n && start.charAt(i) == 'X') {i++;}
            // 跳过 result 中的 'X'
            while (j < n && result.charAt(j) == 'X') {j++;}

            // 只有一方到达末尾，说明非 'X' 字符数量不同
            if (i == n || j == n) {return i == j;}

            char c1 = start.charAt(i);
            char c2 = result.charAt(j);

            // 相对顺序不一致
            if (c1 != c2) {return false;}

            // 'L' 只能向左移动 (i >= j)，'R' 只能向右移动 (i <= j)
            if (c1 == 'L' && i < j) {return false;}
            if (c1 == 'R' && i > j) {return false;}

            i++;
            j++;
        }
        return true;
    }

    /**
     * 771. 宝石与石头
     * @param jewels j
     * @param stones s
     * @return ans
     */
    public int numJewelsInStones(String jewels, String stones) {
        boolean[] maps = new boolean[128];
        for (char c : jewels.toCharArray()) {
            maps[c] = true;
        }
        int ans = 0;
        for (char c : stones.toCharArray()) {
            if (maps[c])  ans++;
        }
        return ans;
    }

    /**
     * 767. 重构字符串
     * 创建一个长度为 n 的字符数组 res，设置偶数下标指针 evenIdx = 0 和奇数下标指针 oddIdx = 1。先把 maxChar 全部间隔填入偶数位（0, 2, 4...），并将它的计数清零。
     * 若 evenIdx < n，继续往偶数位填，偶数位填满后，转向奇数位填入 oddIdx
     * 为什么不会冲突？ 因为没有任何字符的出现次数超过  n/2 ，同一类字符在填充过程中要么全在偶数位隔开，要么跨越奇偶边界（此时末尾的偶数位与开头的奇数位 1 之间隔了整个数组，不可能相邻）。
     *  @param s s
     * @return ans
     */
    public String reorganizeString(String s) {
        int n = s.length();
        int[] counts = new int[26];
        int maxCount = 0;
        char maxChar = 'a';

        for (char c : s.toCharArray()) {
            int idx = c - 'a';
            counts[idx]++;
            if (counts[idx] > maxCount) {
                maxCount = counts[idx];
                maxChar = c;
            }
        }
        // 这个是必要条件，不满足可以提前结束
        if (maxCount > (n + 1) / 2) {return "";}
        char[] res = new char[n];
        int index = 0;

        // 1. 先把出现次数最多的字符放在偶数下标
        while (counts[maxChar - 'a'] > 0) {
            res[index] = maxChar;
            index += 2;
            counts[maxChar - 'a']--;
        }
        // 2. 填充剩余字符
        for (int i = 0; i < 26; i++) {
            while (counts[i] > 0) {
                // 偶数位填满后，切换至奇数位
                if (index >= n) {index = 1;}
                res[index] = (char) ('a' + i);
                index += 2;
                counts[i]--;
            }
        }
        return new String(res);
    }

    /**
     * 763. 划分字母区间
     * 奇偶下标间隔填充
     *
     * @param s s
     * @return ans
     */
    public List<Integer> partitionLabels(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;
        int[] lastIndex = new int[26];
        for (int i = 0; i < n; i++) {
            lastIndex[chars[i] - 'a'] = i;
        }

        List<Integer> ans = new ArrayList<>();
        int start = 0, end = 0;
        for (int i = 0; i < n; i++) {
            end = Math.max(end, lastIndex[chars[i] - 'a']);
            if (i == end) {
                ans.add(end - start + 1);
                start = end + 1;
            }
        }
        return ans;
    }


    /**
     * 748. 最短补全词
     * @param licensePlate l
     * @param words w
     * @return ans
     */
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] map = new int[26];
        int count = 0;
        for (char c : licensePlate.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                map[c - 'a']++;
                count++;
            } else if (c >= 'A' && c <= 'Z') {
                map[c - 'A']++;
                count++;
            }
        }
        String ans = null;
        for (String word : words) {
            if (word.length() < count) continue;
            // 剪枝：如果已有答案且当前单词长度不够短，直接跳过
            if (ans != null && word.length() >= ans.length()) {
                continue;
            }
            if (isValid(word, map)) ans = word;
        }
        return "";
    }

    // 校验 word 是否包含 targetCnt 要求的所有字母及其对应频次
    private boolean isValid(String word, int[] targetCnt) {
        int[] wordCnt = new int[26];
        for (int i = 0; i < word.length(); i++) {
            wordCnt[word.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (wordCnt[i] < targetCnt[i]) {
                return false;
            }
        }
        return true;
    }


    /**
     * 744. 寻找比目标字母大的最小字母
     * @param letters l
     * @param target t
     * @return ans
     */
    public char nextGreatestLetter(char[] letters, char target) {
        if (target < letters[0] || target >= letters[letters.length - 1]) return  letters[0];
        int l = 0, r = letters.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (letters[mid] <= target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return letters[l];
    }


    /**
     * 722. 删除注释
     * @param source s
     * @return ans
     */
    public List<String> removeComments(String[] source) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inBlock = false; // 标记是否处于块注释 /* ... */ 中

        for (String line : source) {
            char[] chars = line.toCharArray();
            int n = chars.length;
            int i = 0;

            while (i < n) {
                if (inBlock) {
                    // 检查块注释闭合符 */
                    if (i + 1 < n && chars[i] == '*' && chars[i + 1] == '/') {
                        inBlock = false;
                        i++; // 跳过 '/'
                    }
                } else {
                    // 检查行注释起始符 //
                    if (i + 1 < n && chars[i] == '/' && chars[i + 1] == '/') {
                        break; // 忽略本行后续所有字符
                    }
                    // 检查块注释起始符 /*
                    else if (i + 1 < n && chars[i] == '/' && chars[i + 1] == '*') {
                        inBlock = true;
                        i++; // 跳过 '*'
                    }
                    // 普通有效字符
                    else {
                        sb.append(chars[i]);
                    }
                }
                i++;
            }

            // 只有当不在块注释中，且当前累加的字符非空时，才存入结果
            if (!inBlock && sb.length() > 0) {
                ans.add(sb.toString());
                sb.setLength(0); // 清空 StringBuilder 准备下一行
            }
        }
        return ans;
    }


    /**
     * 720. 词典中最长的单词
     * @param words w
     * @return ans
     */
    public String longestWord(String[] words) {
        Arrays.sort(words); // 字典序：真前缀一定排在该词前面，"a" < "ab"
        Set<String> buildable = new HashSet<>();
        String answer = "";
        for (String word : words) {
            if (word.length() == 1 || buildable.contains(word.substring(0, word.length() - 1))) {
                buildable.add(word);
                if (word.length() > answer.length()) {
                    answer = word;
                }
            }
        }
        return answer;
    }


    /**
     * 692. 前K个高频单词
     * @param words words
     * @param k k
     * @return ans
     */
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words) {
            map.merge(word, 1, Integer::sum);
        }
        // 比较器写法， 但是会慢点
//        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>(
//                Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
//                        .thenComparing(Map.Entry::getKey)
//                        .reversed()
//        );
        // 用原生三元表达式，不使用 thenComparing 和 reversed() 链式调用
        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>(
                (a, b) -> a.getValue().equals(b.getValue())
                        ? b.getKey().compareTo(a.getKey())  // 频率相同，字典序逆序（小顶堆弹出大的）
                        : Integer.compare(a.getValue(), b.getValue())        // 频率不同，频率升序（小顶堆弹出小的）
        );
        // 如果多出k个数，把排序在前面的去掉
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        // 4. 从堆中取出元素（此时堆顶是第 k 大的元素，弹出顺序是逆序）
        List<String> result = new ArrayList<>(k);
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }

        // 5. 翻转列表得到从高频到低频的最终结果 O(k)
        Collections.reverse(result);
        return result;
    }

    /**
     * 686. 重复叠加字符串匹配
     * @param a a
     * @param b b
     * @return ans
     */
    public int repeatedStringMatch(String a, String b) {
        int lenA = a.length(), lenB = b.length();

        // 计算至少需要重复 a 的次数 C， 向上取整的写法
        // 等同 (int) Math.ceil((double) b.length() / a.length());
        int count = (lenB + lenA - 1) / lenA;

        // 构建重复 C 次的字符串
        StringBuilder sb = new StringBuilder(a.repeat(count));

        if (sb.indexOf(b) != -1) {
            return count;
        }

        // 如果 C 次不够，最多只需要再加一次 a 应对首尾跨边界情况
        sb.append(a);
        if (sb.indexOf(b) != -1) {
            return count + 1;
        }

        return -1;
    }

    /**
     * 680. 验证回文串 II
     * @param s s
     * @return ans
     */
    public boolean validPalindrome(String s) {
        return validPalindrome(s, 0, s.length() -1, false);
    }

    public boolean validPalindrome(String s, int start, int end, boolean del) {
        if (start == end) return true;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end) ) {
                if (del) return false;
                return validPalindrome(s, start + 1, end , true) || validPalindrome(s, start , end - 1 , true);
            }
            start++;
            end--;
        }
        return true;
    }


    /**
     * 678. 有效的括号字符串
     * 贪心算法
     * maxCount：未匹配左括号数量的最大可能值，如果 maxCount 降到了 0 以下，说明即便把前面所有的 * 都当成左括号 ( 来用，右括号 ) 的数量依然超标了。
     * minCount：未匹配左括号数量的最小可能值,当 minCount 变成负数时，说明前面遇到的 * 太多了，如果全部当成右括号 ) 会导致右括号过剩, 下届为0
     * 如果 minCount == 0，说明 0 落在最终的取值区间，返回 true
     * 如果 minCount > 0，说明即使把能当右括号的 * 统统当成右括号，依然有剩余的左括号无法被抵消，返回 false
     * @param s s
     * @return ans
     */

    public boolean checkValidString(String s) {
        int minCount = 0, maxCount = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '(') {
                minCount++;
                maxCount++;
            } else if (c == ')') {
                minCount = Math.max(0, minCount - 1);
                maxCount--;
            } else { // '*'
                minCount = Math.max(0, minCount - 1);
                maxCount++;
            }
            if (maxCount < 0) return false;
        }
        return minCount == 0;
    }

    public boolean checkValidString2(String s) {
        Deque<Integer> leftStack = new ArrayDeque<>();
        Deque<Integer> starStack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                leftStack.push(i);
            } else if (c == '*') {
                starStack.push(i);
            } else { // c == ')'
                if (!leftStack.isEmpty()) {
                    leftStack.pop();
                } else if (!starStack.isEmpty()) {
                    starStack.pop();
                } else {
                    return false;
                }
            }
        }

        // 检查剩余的 '(' 能否被右侧的 '*' 抵消
        while (!leftStack.isEmpty() && !starStack.isEmpty()) {
            if (leftStack.pop() > starStack.pop()) {
                return false;
            }
        }

        return leftStack.isEmpty();
    }

    /**
     *    657. 机器人能否返回原点
     * @param moves moves
     * @return ans
     */
    public boolean judgeCircle(String moves) {
        int x = 0, y = 0;
        for (int i = 0; i < moves.length(); i++) {
            char c = moves.charAt(i);
            if (c == 'R') x++;
            else if (c == 'L') x--;
            else if (c == 'U') y++;
            else if (c == 'D') y--;
        }
        return  x== 0 && y == 0;
    }

    /**
     * 648. 单词替换
     * @param dictionary dict
     * @param sentence sentence
     * @return ans
     */
    public String replaceWords(List<String> dictionary, String sentence) {
        TrieNode root = new TrieNode();

        // 1. 构建前缀树
        for (String dict : dictionary) {
            TrieNode cur = root;
            for (char c : dict.toCharArray()) {
                int idx = c - 'a';
                if (cur.children[idx] == null) {
                    cur.children[idx] = new TrieNode();
                }
                cur = cur.children[idx];
            }
            cur.word = dict; // 标记词根结尾
        }

        // 2. 替换句子中的单词
        StringBuilder sb = new StringBuilder();
        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {
            if (i > 0) sb.append(" ");

            TrieNode cur = root;
            String replacement = words[i];

            for (char c : words[i].toCharArray()) {
                int idx = c - 'a';
                // 没有匹配的前缀，或者已经遇到了最短词根
                if (cur.children[idx] == null || cur.word != null) {
                    break;
                }
                cur = cur.children[idx];
            }

            // 如果找到了匹配的词根，则进行替换
            if (cur.word != null) {
                sb.append(cur.word);
            } else {
                sb.append(replacement);
            }
        }

        return sb.toString();
    }

    /**
     * 609. 在系统中查找重复文件
     * @param paths paths
     * @return ans
     */
    public List<List<String>> findDuplicate(String[] paths) {
        Map<String, List<String>> map1 = new HashMap<>();
        for (String path : paths) {
            String[] split = path.split(" ");
            String base  = split[0];
            for (int i = 1; i < split.length; i++) {
                int idx = split[i].indexOf('(');
                String fileName = split[i].substring(0, idx);
                String context = split[i].substring(idx + 1);
                map1.computeIfAbsent(context, k-> new ArrayList<>()).add(base + "/" + fileName);
            }
        }
       return  map1.values().stream().filter(v-> v.size() > 1).collect(Collectors.toList());
     }

    /**
     * 599. 两个列表的最小索引总和
     * @param list1 list1
     * @param list2 list2
     * @return ans
     */
    public String[] findRestaurant(String[] list1, String[] list2) {
        // 使用小的list构建map，降低空间
        if (list1.length > list2.length) return findRestaurant(list2, list1);
        Map<String, Integer> map1 = new HashMap<>();
        for (int i = 0; i < list1.length; i++) {
            map1.put(list1[i], i);
        }
        List<String> ans = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        // 如果i超过了现有答案的最小min，后续就不需要计算了，可以直接返回
        for (int i = 0; i < list2.length && i <= min; i++) {
            Integer i1 = map1.get(list2[i]);
            if (i1 == null) continue;
            int dist = i1 + i;
            if (dist > min) continue;
            // 有更好的答案，旧的答案清理，更新最少值，然后把当前的字符串添加到列表
            if (dist < min) {
                ans.clear();
                min = dist;
            }
            ans.add(list2[i]);
        }
        return ans.toArray(new String[0]);
    }


    /**
     * 592. 分数加减运算
     * @param expression expression
     * @return ans
     */
    public String fractionAddition(String expression) {
        // 分子，分母
        long x = 0, y = 1;
        int index = 0, n = expression.length();
        while (index < n) {
            // 读取分子
            long x1 = 0, sign = 1;
            if (expression.charAt(index) == '-' || expression.charAt(index) == '+') {
                sign = expression.charAt(index) == '-' ? -1 : 1;
                index++;
            }
            while (index < n && Character.isDigit(expression.charAt(index))) {
                x1 = x1 * 10 + expression.charAt(index) - '0';
                index++;
            }
            x1 = sign * x1;
            index++;

            // 读取分母
            long y1 = 0;
            while (index < n && Character.isDigit(expression.charAt(index))) {
                y1 = y1 * 10 + expression.charAt(index) - '0';
                index++;
            }
            // 直接转为同分母计算
            x = x * y1 + x1 * y;
            y *= y1;
        }
        if (x == 0) {
            return "0/1";
        }
        // 获取最大公约数
        long g = gcd(Math.abs(x), y);
        return x / g + "/" + y / g;
    }

    public long gcd(long a, long b) {
        long remainder = a % b;
        while (remainder != 0) {
            a = b;
            b = remainder;
            remainder = a % b;
        }
        return b;
    }



    /**
     * 583. Delete Operation for Two Strings
     * @param word1 1
     * @param word2 2
     * @return  ans
     */
    public int minDistance2(String word1, String word2) {
        int lcs = longestCommonSubsequence(word1, word2);
        return word1.length() + word2.length() - 2 *lcs;
    }


    /**
     * 1143. 最长公共子序列（Longest Common Subsequence, LCS）
     * @param text1 1
     * @param text2 2
     * @return ans
     */
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();

        // 创建 dp 矩阵：尺寸为 (m + 1) x (n + 1)
        // dp[i][j] 表示 text1 前 i 个字符与 text2 前 j 个字符的最长公共子序列长度
        // 增加 1 行 1 列是为了表示“空字符串”的 base case，防止边界溢出，i = 0 或者j=0 是，LCS = 0
        int[][] dp = new int[m + 1][n + 1];

        // 双重循环遍历字符串的所有组合
        // 注意：i 和 j 对应的是长度，对应字符串的索引是 i - 1 和 j - 1
        for (int i = 1; i <= m; i++) {
            char c1 = text1.charAt(i - 1); // text1 的第 i 个字符

            for (int j = 1; j <= n; j++) {
                char c2 = text2.charAt(j - 1); // text2 的第 j 个字符
                // 情况 1：当前字符相同
                if (c1 == c2) {
                    // 当前字符可以纳入 LCS，长度在去掉这两个字符后的 LCS 基础上 +1
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }
                // 情况 2：当前字符不同
                else {
                    // 当前字符无法同时选中，取“舍弃 c1”或“舍弃 c2”这两种情况中的最大值
                    // dp[i-1][j] : 不考虑 text1 的当前字符 c1
                    // dp[i][j-1] : 不考虑 text2 的当前字符 c2
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // 最终答案存放在右下角，即完整 text1 和完整 text2 的 LCS 长度
        return dp[m][n];
    }


    /**
     * 567. Permutation in String
     * 初始化约束：先把 s1 中出现的字符频次在 cnt 数组中记为负数（即 cnt[c]--）。
     * 初始时，所有字符的 cnt 都不超过 0，且总计数为 -n。
     * 维持规则：移动右指针 right 扩展窗口，将进入窗口的字符频次加 1（cnt[x]++）。只要 cnt 中任意字符的值大于 0，就代表这个字符在当前窗口里超量了。
     * 收缩窗口：一旦某个字符频次超过 0，就必须右移左指针 left 缩小窗口，把离开窗口的字符频次减 1（--cnt），直到 cnt 中不再有大于 0 的字符。
     * @param s1 s1
     * @param s2 s2
     * @return ans
     */
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;

        // 1. 预处理 s1 的字符频次，全部记为负数（欠账状态）
        int[] cnt = new int[26];
        for (int i = 0; i < n; ++i) {
            --cnt[s1.charAt(i) - 'a'];
        }

        int left = 0;
        // 2. 移动右指针，不断把字符纳入窗口
        for (int right = 0; right < m; ++right) {
            int x = s2.charAt(right) - 'a';
            // 加入字符，频次加 1
            ++cnt[x];
            // 3. 如果加入 x 后导致该字符超量（>0），收缩左指针，直到 x 不再超量
            while (cnt[x] > 0) {
                --cnt[s2.charAt(left) - 'a'];
                ++left;
            }

            // 4. 在没有字符超量的前提下，窗口长度达到 n 即可判定成功
            if (right - left + 1 == n) {
                return true;
            }
        }
        return false;
    }

    /**
     * 557. 反转字符串中的单词 III
     * @param s s
     * @return ans
     */
    public String reverseWords3(String s) {
       return Arrays.stream(s.split(" ")).map(v -> new StringBuilder(v).reverse().toString())
                .collect(Collectors.joining(" "));
    }


    /**
     * 556. 下一个更大元素 III
     * @param n n
     * @return ans
     */
    public int nextGreaterElement(int n) {
        char[] nums = Integer.toString(n).toCharArray();
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i < 0) {
            return -1;
        }
        int j = nums.length - 1;
        while (j >= 0 && nums[i] >= nums[j]) {
            j--;
        }
        swap(nums, i, j);
        reverse(nums, i + 1 , nums.length -1);
        long ans = Long.parseLong(new String(nums));
        return ans > Integer.MAX_VALUE ? -1 : (int) ans;
    }

    /**
     * 551. 学生出勤记录 I
     * @param s s
     * @return ans
     */
    public boolean checkRecord(String s) {
        int a = 0;
        int l = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'A')  {
                if (++a == 2) return false;
            }
            else if (c == 'L') {
                 if (++l >= 3) return false;
                continue;
            }
            l = 0;
        }
        return true;
    }


    /**
     * 541. 反转字符串 II
     * @param s s
     * @param k k
     * @return ans
     */
    public String reverseStr(String s, int k) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i = i+2*k) {
            for (int j = Math.min(i+k-1, s.length() -1); j >= i ; j--) {
                sb.append(s.charAt(j));
            }
            if (i+k < s.length()) sb.append(s, i+k, Math.min(i+2*k, s.length()));
        }
        return sb.toString();
    }

    /**
     * 539. 最小时间差
     * @param timePoints list
     * @return ans
     */
    public int findMinDifference(List<String> timePoints) {
        // 最多只有1440分钟，多了就说明一定有重复
        if (timePoints.size() > 1440) {
            return 0;
        }
        timePoints.sort(Comparator.naturalOrder());
        int ans =  strToTime(timePoints.get(0)) + 1440 - strToTime(timePoints.get(timePoints.size() -1));
        for (int i = 0; i < timePoints.size() -1; i++) {
           int diff =  strToTime(timePoints.get(i+1)) - strToTime(timePoints.get(i));
           ans = Math.min(ans, diff);
           // 0是最小值了，可以直接返回
           if (ans == 0) { return 0; }
        }
        return ans;
    }
    private int strToTime(String s) {
        String[] split = s.split(":");
        int hour = Integer.parseInt(split[0]);
        int minute = Integer.parseInt(split[1]);
        return hour * 60 + minute;
    }


    /**
     * 537. 复数乘法
     * 公式为：\((a+bi)(c+di) = (ac-bd) + (ad+bc)i\)。
     * 展开括号：像普通多项式一样做乘法，得到 \(ac + adi + bci + bdi^2\)
     * 替换 \(i^{2}\)：因为 \(i^2 = -1\)，所以最后一项 \(bdi^{2}\) 变成 \(-bd\)
     * @param num1 num1
     * @param num2 num2
     * @return ans
     */
    public String complexNumberMultiply(String num1, String num2) {
        int p1 = num1.indexOf("+");
        int p2 = num2.indexOf("+");
        int a = Integer.parseInt(num1.substring(0, p1));
        int b = Integer.parseInt(num1.substring(p1 + 1, num1.length() -1));
        int c = Integer.parseInt(num2.substring(0, p2));
        int d = Integer.parseInt(num2.substring(p2 + 1, num2.length() -1));
        int n1 = a *c -b *d;
        int n2 = a *d + b*c;
        return  n1 +  "+" + n2 + "i";
    }


    /**
     * 524. 通过删除字母匹配到字典里最长单词
     * @param s s
     * @param dictionary dict
     * @return ans
     */
    public String findLongestWord(String s, List<String> dictionary) {
        String ans = "";
        for (String dic : dictionary) {
            if (!isSubseq(dic, s)) continue;
            // 返回长度最长且字母序最小的字符串
            if (dic.length() > ans.length() || (dic.length() == ans.length() && dic.compareTo(ans) < 0 ) ) {ans = dic;}
        }
        return ans;
    }

    /**
     * 用来判断s 是否为t的子序列，
     * @param s s
     * @param t t
     * @return ans
     */
    public boolean isSubseq(String s, String t) {
        int ptS = 0, ptT = 0;
        while (ptS < s.length() && ptT < t.length()) {
            if (s.charAt(ptS) == t.charAt(ptT)) {
                ++ptS;
            }
            ++ptT;
        }
        return ptS == s.length();
    }


    /**
     * 522. 最长特殊序列 II
     * @param strs strs
     * @return ans
     */
    public int findLUSlength(String[] strs) {
        int ans = -1;
        for (int i = 0; i < strs.length; i++) {
            boolean check = true;
            for (int j = 0; j < strs.length; j++) {
                if (i == j) continue;
                check = !isSubseq(strs[i], strs[j]);
                if (!check) break;
            }
            if (check) {
                ans = Math.max(ans, strs[i].length());
            }
        }
        return ans;
    }



    /**
     * 521. 最长特殊序列 Ⅰ
     * @param a a
     * @param b b
     * @return ans
     */
    public int findLUSlength(String a, String b) {
        return !a.equals(b) ? Math.max(a.length(), b.length()) : -1;
    }

    /**
     * 520. 检测大写字母
     * @param word word
     * @return ans
     */
    public boolean detectCapitalUse(String word) {
        if (word.length() <= 1) return true;
        boolean isUpper = Character.isUpperCase(word.charAt(1));
        if (isUpper && Character.isLowerCase(word.charAt(0))) return false;
        for (int i = 2; i < word.length(); i++) {
            if (isUpper) {
                 if (Character.isLowerCase(word.charAt(i))) return false;
             } else if (Character.isUpperCase(word.charAt(i))) return false;
        }
        return true;
    }

    /**
     * 500. 键盘行
     * @param words words
     * @return ans
     */
    public String[] findWords(String[] words) {
        // 字符mapping到的行数，方便查找判断
        String mapString = "12210111011122000010020202";
        List<String> ans = new ArrayList<>();
        for (String word : words) {
            int i;
            char c = mapString.charAt(Character.toLowerCase(word.charAt(0)) - 'a');
            for (i = 1; i < word.length(); i++) {
                if (mapString.charAt(Character.toLowerCase(word.charAt(i)) - 'a') != c) { break;}
            }
            // 说明没有触发break，都是同一行
            if (i == word.length()) ans.add(word);
        }
        return ans.toArray(new String[0]);
    }

    /**
     * 482. 密钥格式化
     * @param s s
     * @param k k
     * @return ans
     */
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder ans = new StringBuilder();
        int cnt = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '-') continue;
            cnt++;
            ans.append(Character.toUpperCase(s.charAt(i)));
            if (cnt % k == 0) ans.append("-");
        }
        if (ans.length() > 0 && ans.charAt(ans.length() - 1) == '-') ans.deleteCharAt(ans.length() - 1);
        return ans.reverse().toString();
    }


    public String validIPAddress(String queryIP) {
        if (queryIP.length() < 7 || queryIP.length() >= 40) return "Neither";
        if (queryIP.contains(".")) {
            if (queryIP.startsWith(".") || queryIP.endsWith(".")) return "Neither";
            if (queryIP.length() > 15) return "Neither";
            String[] split = queryIP.split("\\.");
            if (split.length != 4) return "Neither";
            for (String s : split) {
                if (s.isEmpty() || (s.length() > 1 &&s.charAt(0) == '0') || s.length() > 3 || s.compareTo("255") > 0) return "Neither";
                for (int i = 0; i < s.length(); i++) {
                   if (!Character.isDigit(s.charAt(i))  ) return "Neither";
                }
            }
            return "IPv4";
        } else if (queryIP.contains(":")) {
            if (queryIP.startsWith(":") || queryIP.endsWith(":")) return "Neither";
            String[] split = queryIP.split(":");
            if (split.length != 8) return "Neither";
            for (String s : split) {
                if (s.isEmpty() || s.length() > 4 || s.compareTo("ffff") > 0) return "Neither";
                for (int i = 0; i < s.length(); i++) {
                    if (!Character.isLetterOrDigit(s.charAt(i)) || Character.toLowerCase(s.charAt(i)) > 'f') return "Neither";
                }
            }
            return "IPv6";
        }
        return "Neither";
    }


    /**
     * 467. 环绕字符串中唯一的子字符串
     * @param s s
     * @return ans
     */
    public int findSubstringInWraproundString(String s) {
        // dp[i] 表示以字符 ('a' + i) 结尾的最长合法子串长度
        int[] dp = new int[26];
        // 当前连续递增子串的长度
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            // 字符之差为 1 或 -25
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1 ) {
                k++;
            } else {
                // 重新开始计算连续长度
                k = 1;
            }
            // 更新以当前字符结尾的最长连续长度（自动去重）
            int index = s.charAt(i) - 'a';
            dp[index] = Math.max(dp[index], k);
        }
        // 累加所有以不同字符结尾的子串数量
        return Arrays.stream(dp).sum();
    }


    /**
     * 459. 重复的子字符串
     * @param s s
     * @return ans
     */
    public boolean repeatedSubstringPattern(String s) {
//        return (s + s).indexOf(s, 1) != s.length();
        int n = s.length();
        for (int i = 0; i < n/2; i++) {
            if (s.charAt(0) != s.charAt(i+1) || s.charAt(i) != s.charAt(n -1)) continue;
            // 子串长度
            int len = i + 1;
            if (n % len != 0) continue;
            // 判断是否由 s[0, len) 重复构成，不用 repeat（Java 11 才有）
            int j = len;
            while (j < n && s.charAt(j) == s.charAt(j % len)) {
                j++;
            }
            if (j == n) return true;
        }
        return false;
    }

    public int compress(char[] chars) {
        int l = 1, r = 1;
        int num = 1;
        char before = chars[0];
        while (r < chars.length) {
            if (chars[r] == before) {
                num++;
                if (num == 1) l++;
                before = chars[r];
            } else {
                before = chars[r];
                if (num > 1) {
                    String numStr = Integer.toString(num);
                    for (int i = 0; i < numStr.length(); i++) {
                        chars[l++] = numStr.charAt(i);
                    }
                    num = 1;
                }
                chars[l++] = before;
            }
            r++;
        }
        if (num > 1) {
            String numStr = Integer.toString(num);
            for (int i = 0; i < numStr.length(); i++) {
                chars[l++] = numStr.charAt(i);
            }
        }
        return l;
    }


    public List<Integer> findAnagrams(String s, String p) {
        if (p.length() > s.length()) return Collections.emptyList();
        int[] map = new int[128];
        for (int i = 0; i < p.length(); i++) {
            map[p.charAt(i)]++;
        }
        List<Integer> ans = new ArrayList<>();
        int start = 0;
        int end = 0;
        int cur = 0;
        while(end < s.length()) {
            if (map[s.charAt(end)] == 0 ) {
              if (start < end) {map[s.charAt(start)]++; start++; cur--;}
              else { end++; start = end;}
              continue;
            }
            map[s.charAt(end)]--;
            cur++;
            if (cur == p.length()) {ans.add(start); map[s.charAt(start)]++; start++;cur--; }
            end++;
        }
        return ans;
    }


    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                ans.add("FizzBuzz");
            } else if (i % 3 == 0) {
                ans.add("Fizz");
            }  else if (i % 5 == 0) {
                ans.add("Buzz");
            }else  {
                ans.add(String.valueOf(i));
            }
        }
        return ans;
    }

    public int longestPalindrome(String s) {
        int[] chars = new int[128];
        for (int i = 0; i < s.length(); i++) chars[s.charAt(i)]++;
        int max = 0;
        for (int i = 0; i < 128; i++) {
            // 如果是偶数全部取，奇数还要减一，&1如果是奇数刚好是1
            max += chars[i] - (chars[i] & 1);
        }
        // 因为中间还可以有1位，如果有多余的字符，可以放到中间
        return max == s.length() ? max : max + 1;
    }


    public int longestSubstring(String s, int k) {
        int n = s.length();
        return longestSubstringDfs(s, 0, n - 1, k);
    }

    public int longestSubstringDfs(String s, int l, int r, int k) {
        int[] cnt = new int[26];
        for (int i = l; i <= r; i++) {
            cnt[s.charAt(i) - 'a']++;
        }

        char split = 0;
        for (int i = 0; i < 26; i++) {
            if (cnt[i] > 0 && cnt[i] < k) {
                split = (char) (i + 'a');
                break;
            }
        }
        if (split == 0) {
            return r - l + 1;
        }

        int i = l;
        int ret = 0;
        while (i <= r) {
            while (i <= r && s.charAt(i) == split) {
                i++;
            }
            if (i > r) {
                break;
            }
            int start = i;
            while (i <= r && s.charAt(i) != split) {
                i++;
            }

            int length = longestSubstringDfs(s, start, i - 1, k);
            ret = Math.max(ret, length);
        }
        return ret;
    }



    // a1[2[b]c]d
    public String decodeString(String s) {
        if  (s == null || s.isEmpty()) {
            return s;
        }
        LinkedList<StringBuilder> strStack = new LinkedList<>();
        LinkedList<Integer> numStack = new LinkedList<>();
        strStack.push(new StringBuilder());
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int j = i + 1;
                while (j < s.length() && Character.isDigit(s.charAt(j))) {j++;}
                int num = Integer.parseInt(s.substring(i, j));
                numStack.push(num);
                i = j - 1;
            }
            else if (c == '[') {
                strStack.push(new StringBuilder());
            } else if( c == ']') {
                if (!numStack.isEmpty() && strStack.size() > 1) {
                    StringBuilder pop1 = strStack.pop();
                    int num = numStack.pop();
                    while (--num >= 0) {
                        strStack.peek().append(pop1);
                    }
                }
            } else {
                strStack.peek().append(c);
            }
            i++;
        }
        return strStack.peek().toString();
    }

    public boolean validUtf8(int[] data) {
        if (data == null || data.length == 0) {return true;}
        int sub = 0;
        for (int datum : data) {
            if (sub == 0) {
                if ((datum & 0xc0) == 0x80) {
                    return false;
                } else if ((datum & 0x80) == 0) {
                    continue;
                } else if ((datum & 0xe0) == 0xc0) {
                    sub = 1;
                } else if ((datum & 0xf0) == 0xe0) {
                    sub = 2;
                } else  if ((datum & 0xf8) == 0xf0) {
                    sub = 3;
                }else {
                    return false ;
                }
            } else {
                if ((datum & 0xc0) == 0x80 && sub > 0) {
                    sub--;
                } else {
                    return false;
                }
            }
        }
        return sub == 0;
    }


    public int countSegments(String s) {
        if (s == null || s.isEmpty()) return 0;
        int ans = 0;
        int i = 0;
        boolean found = false;
        while(i < s.length()) {
            if (s.charAt(i) != ' ') {
               if (!found) {ans++; found = true;}
            }  else {
                found = false;
            }
            i++;
        }
        return ans;
    }



    public String originalDigits(String s) {
        int [] c = new int[128];
        for (int i = 0; i < s.length(); i++) {
            c[s.charAt(i) ]++;
        }

        int[] cnt = new int[10];
        cnt[0] = c['z' ];
        cnt[2] = c['w'];
        cnt[4] = c['u'];
        cnt[6] = c['x'];
        cnt[8] = c['g'];

        cnt[3] = c['h'] - cnt[8];
        cnt[5] = c['f'] - cnt[4];
        cnt[7] = c['s'] - cnt[6];

        cnt[1] = c['o'] - cnt[0] - cnt[2] - cnt[4];

        cnt[9] = c['i'] - cnt[5] - cnt[6] - cnt[8];

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < 10; ++i) {
            for (int j = 0; j < cnt[i]; ++j) {
                ans.append(i);
            }
        }
        return ans.toString();
    }

    public boolean isSubsequence(String s, String t) {
        if (s == null || s.isEmpty()) {return true;}
        int s1 = 0, t1 = 0;
        while (s1 < s.length() && t1 < t.length() ) {
            if (s.charAt(s1) == t.charAt(t1++)) {s1++;}
        }
        return s1 == s.length();
    }

    public char findTheDifference(String s, String t) {
        if (s == null || s.isEmpty()) {return t.charAt(0);}
        char res = 0;
        for (int i = 0; i < s.length(); i++) {
            res ^= s.charAt(i);
        }
        for (int i = 0; i < t.length(); i++) {
            res ^= t.charAt(i);
        }
        return res;
    }


    public int lengthLongestPath(String input) {
        if (input == null || input.isEmpty()) { return 0; }
        List<Integer> dir = new ArrayList<>();
        dir.add(0);
        int cur = 0;
        int level = 1;
        int max = 0;
        boolean isFile = false;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '\t') { level++; }
            else if (c == '\n') {
                    if (isFile) {
                        max = Math.max(max, cur + dir.get(level - 1));
                    } else {
                        if (level >= dir.size()) {
                            dir.add(dir.get(level - 1) + cur + 1);
                        } else {
                            dir.set(level, dir.get(level - 1) + cur + 1);
                        }
                    }
                    cur = 0;
                    level = 1;
                    isFile = false;
            } else {
                if (c == '.') isFile = true;
                cur++;
            }
        }
        if (isFile) {
            max = Math.max(max, cur + dir.get(level - 1));
        }
        return max;
    }

    boolean isBase(char c) {
       return "aeiouAEIOU".indexOf(c) != -1;
    }

    public String reverseVowels(String s) {
        int n = s.length();
        int i= 0, j = n-1;
        char[] chars = s.toCharArray();
        while (i <= j) {
            while(i < j && !isBase(chars[i])) {
                i++;
            }
            while(i < j && !isBase(chars[j])) {
                j--;
            }
            swap(chars, i, j);
            i++;j--;
        }
        return new String(chars);
    }



    public void reverseString(char[] s) {
         int i = 0, j = s.length -1;
        while (i < j) {
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++; j--;
        }
    }


    public String removeDuplicateLetters(String s) {
        int n = s.length();
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        boolean[] vis = new boolean[26];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int idx = c - 'a';
            if (vis[idx]) {count[idx]--; continue;}
            while(sb.length() >0 && sb.charAt(sb.length() -1) > c) {
                if (count[sb.charAt(sb.length() - 1) - 'a'] > 0) {
                    vis[sb.charAt(sb.length() - 1) - 'a'] = false;
                    sb.deleteCharAt(sb.length() - 1);
                } else {
                    break;
                }
            }
            vis[idx] = true;
            sb.append(c);
            count[idx]--;
        }
        return sb.toString();
    }


    /**
     * 306. 累加数
     * <a href="https://leetcode.cn/problems/additive-number">306. 累加数</a>
     * @param num num
     * @return ans
     */
    public boolean isAdditiveNumber(String num) {
        if(num.length() < 3) return false;
        return isAdditiveNumber(num, 0, 0 );
    }

    public boolean isAdditiveNumber(String num , int firstLen, int secondLen) {
        if(num.length() < 3) return false;
        if (firstLen > num.length() - secondLen ||  secondLen > num.length() - firstLen) return false;
        long numi;
        long numj;
        //  如果指定了长度
        if (firstLen != 0 && secondLen != 0) {
            numi = Long.parseLong(num.substring(0, firstLen));
            numj = Long.parseLong(num.substring(firstLen , firstLen + secondLen));
            String sum = String.valueOf(numi +numj);
            String remain = num.substring(firstLen + secondLen);
            if (remain.equals(sum)) { return true; }
            if (remain.startsWith(sum)) {
                return isAdditiveNumber(num.substring(firstLen), secondLen, sum.length());
            }
            return false;
        } else {
            // 没有指定长度
            for (int i = 0; i < num.length() / 2; i++) {
                if(num.charAt(0) == '0' && i > 0) return false;
                numi = Long.parseLong(num.substring(0, i +1));
                for (int j = i+1; j < num.length()-1; j++) {
                    if (num.charAt(i +1) == '0' && j > i+1) break;
                    numj = Long.parseLong(num.substring(i+1, j+1));
                    if (num.length() - j -1 < (j-i) || num.length() - j -1  < i ) {break;}
                    String sum = String.valueOf(numi +numj);
                    String remain = num.substring(j + 1);
                    if (remain.equals(sum)) { return true; }
                    if (remain.startsWith(sum)) {
                        boolean f2 = isAdditiveNumber(num.substring(i+1), j-i, sum.length());
                        if (f2) {return true;}
                    }
                }
            }
        }
        return false;
    }

    public boolean isAdditiveNumber2(String num) {
        int n = num.length();
        for (int secondStart = 1; secondStart < n - 1; ++secondStart) {
            if (num.charAt(0) == '0' && secondStart != 1) {
                break;
            }
            for (int secondEnd = secondStart; secondEnd < n - 1; ++secondEnd) {
                if (num.charAt(secondStart) == '0' && secondStart != secondEnd) {
                    break;
                }
                if (valid(secondStart, secondEnd, num)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean valid(int secondStart, int secondEnd, String num) {
        int n = num.length();
        int firstStart = 0, firstEnd = secondStart - 1;
        while (secondEnd <= n - 1) {
            String third = stringAdd(num, firstStart, firstEnd, secondStart, secondEnd);
            int thirdStart = secondEnd + 1;
            int thirdEnd = secondEnd + third.length();
            if (thirdEnd >= n || !num.substring(thirdStart, thirdEnd + 1).equals(third)) {
                break;
            }
            if (thirdEnd == n - 1) {
                return true;
            }
            firstStart = secondStart;
            firstEnd = secondEnd;
            secondStart = thirdStart;
            secondEnd = thirdEnd;
        }
        return false;
    }

    public String stringAdd(String s, int firstStart, int firstEnd, int secondStart, int secondEnd) {
        StringBuffer third = new StringBuffer();
        int carry = 0, cur = 0;
        while (firstEnd >= firstStart || secondEnd >= secondStart || carry != 0) {
            cur = carry;
            if (firstEnd >= firstStart) {
                cur += s.charAt(firstEnd) - '0';
                --firstEnd;
            }
            if (secondEnd >= secondStart) {
                cur += s.charAt(secondEnd) - '0';
                --secondEnd;
            }
            carry = cur / 10;
            cur %= 10;
            third.append((char) (cur + '0'));
        }
        third.reverse();
        return third.toString();
    }



    /**
     * 299. 猜数字游戏
     * <a href="https://leetcode.cn/problems/bulls-and-cows">299. 猜数字游戏</a>
     * @param secret secret
     * @param guess guess
     * @return ans
     */
    public String getHint(String secret, String guess) {
       int[] s =  new int[10];
       int[] g =  new int[10];
       int a= 0 , b = 0, si, gi;
        for (int i = 0; i < secret.length(); i++) {
            si = secret.charAt(i) ;
            gi = guess.charAt(i);
            if (si == gi) {
                a++;
            } else {
                s[si - '0']++;
                g[gi - '0']++;
            }
        }
        for (int i = 0; i < 10; i++) {
            b += Math.min(s[i],g[i]);
        }
        return String.format("%dA%dB", a, b);
    }


    /**
     * 291. 单词规律 II
     * <a href="https://leetcode.cn/problems/word-pattern-ii/">291. 单词规律 II</a>
     * @param pattern pattern
     * @param s s
     * @return ans
     */
    public boolean wordPatternMatch(String pattern, String s) {
        return wordPatternMatchDfs(pattern,s ,0,0,new HashMap<>(),new HashSet<>());
    }

    private boolean wordPatternMatchDfs(String pattern, String s, int idx1, int idx2, Map<Character,String>map, Set<String>hashSet) {
        int patternLength = pattern.length();
        if (idx1 == patternLength) {
            //保证每个s没有未匹配到的部分
            if (idx2 == s.length())
                return true;
            else
                return false;
        }
        // 匹配过
        char pch = pattern.charAt(idx1);
        if(map.containsKey(pch)){
            String str = map.get(pch);
            if (idx2 + str.length() <= s.length() &&  s.substring(idx2, idx2+ str.length()).equals(str))
                return wordPatternMatchDfs(pattern, s, idx1 + 1, idx2 +str.length(), map, hashSet);
            else
                return false;
        }
        //没添加过
        for (int i = idx2 + 1; i <= s.length(); i++) {
            String str = s.substring(idx2, i);
            if (!hashSet.contains(str)) {
                hashSet.add(str);
                map.put(pch, str);
                if (wordPatternMatchDfs(pattern,s,idx1+1,i, map, hashSet)) return true;
                map.remove(pch);
                hashSet.remove(str);
            }
        }
        return false;
    }


    /**
     * 290. 单词规律
     * <a href="https://leetcode.cn/problems/word-pattern">290. 单词规律</a>
     * @param pattern pattern
     * @param s s
     * @return ans
     */
    public boolean wordPattern(String pattern, String s) {
        String[] s1 = s.split(" ");
        if (pattern.length() != s1.length) return false;
        Map<Character, String> map1 = new HashMap<>();
        Map<String, Character> map2 = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            String v1 = map1.get(pattern.charAt(i));
            Character v2 = map2.get(s1[i]);
            if ((v1 != null && v2 == null) || (v1 == null && v2 != null)) {
                return false;
            }
            if (v1 == null && v2 == null) {
                map1.put(pattern.charAt(i), s1[i]);
                map2.put(s1[i], pattern.charAt(i));
                continue;
            }
            if (!v1.equals(s1[i]) || v2 != pattern.charAt(i)) {
                return false;
            }
        }
        return true;
    }


    public List<String> generatePalindromes(String s) {
        int[] map =  new int[26];
        for (int i = 0; i < s.length(); i++) {
            map[s.charAt(i) - 'a']++;
        }
        int remain = 0 ;
        for (int i = 0; i < 26; i++) {
            if ((map[i] & 1) == 1) {
                remain++;
            }
        }
        // 如果不能构成构成，返回空
        if ( !(remain == 0 ||( (s.length()&1) == 1 && remain == 1))) {
            return Collections.emptyList();
        }
        char ch = 0;
        int k = 0;
        char[] st = new char[s.length()/2];
        for (int i = 0; i < map.length; i++) {
            if (map[i] % 2 == 1) {
                ch = (char) (i + 'a');
            }
            for (int j = 0; j < map[i]/2; j++) {
                st[k++] = (char) (i + 'a');
            }
        }
        Set< String > set = new HashSet < > ();
        permute(st, 0, ch, set);
        return new ArrayList<>(set);
    }

    void permute(char[] st, int l, char ch, Set< String > set) {
        if (l == st.length) {
            set.add(new String(st) + (ch == 0 ? "" : ch) + new StringBuffer(new String(st)).reverse());
        } else {
            for (int i = l; i < st.length; i++) {
                if (st[l] != st[i] || l == i) {
                    swap(st, l, i);
                    permute(st, l + 1, ch, set);
                    swap(st, l, i);
                }
            }
        }
    }


    /**
     * 266. 回文排列
     * <a href="https://leetcode.cn/problems/palindrome-permutation/">266. 回文排列</a>
     * @param s s
     * @return ans
     */
    public boolean canPermutePalindrome(String s) {
        int[] ch =  new int[26];
        for (int i = 0; i < s.length(); i++) {
            ch[s.charAt(i) - 'a']++;
        }
        int remain = 0 ;
        for (int i = 0; i < 26; i++) {
            if ((ch[i] & 1) == 1) {
                remain++;
            }
        }
        return remain == 0 ||( (s.length()&1) == 1 && remain == 1);
    }


    /**
     * 254. 因子的组合
     * <a href="https://leetcode.cn/problems/factor-combinations/">254. 因子的组合</a>
     *
     * @param n
     * @return ans
     */
    public List<List<Integer>> getFactors(int n) {
        if (n == 1 || n == 2) return new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        return getFactorsSub(n, 2, l, ans);
    }

    /**
     * 因子的组合 递归
     *
     * @param n     分解的数
     * @param start 开始数，这个为了解决重复
     * @param l     递归的记录
     * @param ans   答案
     * @return 答案
     */
    public List<List<Integer>> getFactorsSub(int n, int start, List<Integer> l, List<List<Integer>> ans) {
        if (l.size() > 0) {
            ArrayList<Integer> t = new ArrayList<>(l);
            t.add(n);
            ans.add(t);
        }
        for (int i = start; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                l.add(i);
                getFactorsSub(n / i, i, l, ans);
                l.remove(l.size() - 1);
            }
        }
        return ans;
    }


    /**
     * 249. 移位字符串分组
     * <a href="https://leetcode.cn/problems/group-shifted-strings/">249. 移位字符串分组</a>
     *
     * @param strings s
     * @return ans
     */
    public List<List<String>> groupStrings(String[] strings) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strings) {
            int[] group = genGroup(s);
            String key = Arrays.toString(group);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    int[] genGroup(String s1) {
        if (s1.length() == 1) return new int[0];
        int[] group = new int[s1.length()];
        for (int i = 1; i < s1.length(); i++) {
            group[i] = (s1.charAt(i) - s1.charAt(i - 1) + 26) % 26;
        }
        return group;
    }


    /**
     * 247. 中心对称数 II
     * <a href="https://leetcode.cn/problems/strobogrammatic-number-ii/">247. 中心对称数 II</a>
     *
     * @param n n
     * @return ans
     */
    public List<String> findStrobogrammatic(int n) {
        List<String> list = findStrobogrammatic0(n);
        int size = list.size();
        for (int i = size - 1; i >= 0; i--) {
            String s = list.get(i);
            if (s.length() > 1 && s.charAt(0) == '0') {
                list.remove(i);
            }
        }
        return list;
    }

    public List<String> findStrobogrammatic0(int n) {
        List<String> list = new ArrayList<>();
        if (n == 0) {
            list.add("");
        } else if (n == 1) {
            list.add("0");
            list.add("1");
            list.add("8");
        } else {
            List<String> subList = findStrobogrammatic0(n - 2);
            for (String pre : subList) {
                list.add("0" + pre + "0");
                list.add("1" + pre + "1");
                list.add("8" + pre + "8");
                list.add("6" + pre + "9");
                list.add("9" + pre + "6");
            }
        }
        return list;
    }


    /**
     * 246. 中心对称数
     * <a href="https://leetcode.cn/problems/strobogrammatic-number">246. 中心对称数</a>
     */
    public boolean isStrobogrammatic(String num) {
        for (int i = 0; i <= num.length() / 2; i++) {
            char c1 = num.charAt(i);
            char c2 = num.charAt(num.length() - i - 1);
            if ((c1 == '0' || c1 == '1' || c1 == '8') && c1 == c2) {
            } else if (c1 == '6' && c2 == '9' || c1 == '9' && c2 == '6') {
            } else {
                return false;
            }
        }
        return true;
    }

    /**
     * 242. 有效的字母异位词
     * https://leetcode.cn/problems/valid-anagram/description/
     *
     * @param s s
     * @param t t
     * @return ans
     */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] str1 = s.toCharArray();
        char[] str2 = t.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        return Arrays.equals(str1, str2);
    }


    public boolean isAnagram2(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map1 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            Character c = t.charAt(i);
            if (map1.getOrDefault(c, 0) < 1) {
                return false;
            }
            map1.put(c, map1.get(c) - 1);
        }
        return true;
    }


    static final int ADDITION = -1;
    static final int SUBTRACTION = -2;
    static final int MULTIPLICATION = -3;

    /**
     * 241. 为运算表达式设计优先级
     * <a href="https://leetcode.cn/problems/different-ways-to-add-parentheses/description/">...</a>
     *
     * @param expression 表达式
     * @return ans
     */
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> ops = new ArrayList<>();
        String[] op = expression.split("\\d+");
        String[] nums = expression.split("[+\\-*]");
        ops.add(Integer.valueOf(nums[0]));
        for (int i = 1; i < op.length; i++) {
            switch (op[i]) {
                case "+":
                    ops.add(ADDITION);
                    break;
                case "-":
                    ops.add(SUBTRACTION);
                    break;
                case "*":
                    ops.add(MULTIPLICATION);
                    break;
                default:
                    break;
            }
            ops.add(Integer.valueOf(nums[i]));
        }
        List[][] dp = new ArrayList[ops.size()][ops.size()];
        for (int i = 0; i < ops.size(); i++) {
            for (int j = 0; j < ops.size(); j++) {
                dp[i][j] = new ArrayList<>();
            }
        }
        return diffWaysToCompute(dp, 0, ops.size() - 1, ops);
    }

    public List<Integer> diffWaysToCompute(List<Integer>[][] dp, int l, int r, List<Integer> ops) {
        if (dp[l][r].isEmpty()) {
            if (l == r) {
                dp[l][r].add(ops.get(l));
            } else {
                for (int i = l; i < r; i += 2) {
                    List<Integer> left = diffWaysToCompute(dp, l, i, ops);
                    List<Integer> right = diffWaysToCompute(dp, i + 2, r, ops);
                    for (int lv : left) {
                        for (int rv : right) {
                            if (ops.get(i + 1) == ADDITION) {
                                dp[l][r].add(lv + rv);
                            } else if (ops.get(i + 1) == SUBTRACTION) {
                                dp[l][r].add(lv - rv);
                            } else {
                                dp[l][r].add(lv * rv);
                            }
                        }
                    }
                }
            }
        }
        return dp[l][r];
    }


    /**
     * 227. 基本计算器 II
     * <a href="https://leetcode.cn/problems/basic-calculator-ii/description/">leetcode地址</a>
     *
     * @param s 表达式
     * @return 结果
     */
    public int calculate(String s) {
        int ans = 0;
        Deque<Integer> stackNums = new LinkedList<>();
        int num = 0;
        // 提前把数字push到stack，遇到下一个运算符，就开始算上一次，因为这样保证了前一个操作数在stack
        char preSign = '+';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + c - '0';
            }
            // 如果计算到最好一位，无论是什么数字还是空格都要做最后一次运算
            if ((Character.isDigit(c) || c == ' ') && i != s.length() - 1) continue;
            switch (preSign) {
                case '+':
                    stackNums.push(num);
                    break;
                case '-':
                    stackNums.push(-num);
                    ;
                    break;
                case '*':
                    stackNums.push(stackNums.pop() * num);
                    break;
                case '/':
                    stackNums.push(stackNums.pop() / num);
                    break;
                default:
                    break;
            }
            preSign = c;
            num = 0;
        }
        while (!stackNums.isEmpty()) {
            ans += stackNums.pop();
        }
        return ans;
    }


    /**
     * 205. 同构字符串
     * https://leetcode.cn/problems/isomorphic-strings/description/
     *
     * @param s
     * @param t
     * @return
     */
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
        if (s.length() != t.length()) return false;
        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);
            if (map1.getOrDefault(c1, c2) != c2) {
                return false;
            }
            if (map2.getOrDefault(c2, c1) != c1) {
                return false;
            }
            map1.put(c1, c2);
            map2.put(c2, c1);
        }
        return true;
    }

    /**
     * 202. 快乐数
     * https://leetcode.cn/problems/happy-number/solutions/224894/kuai-le-shu-by-leetcode-solution/
     * 快慢指针
     *
     * @param n
     * @return
     */
    public boolean isHappy(int n) {
        int slowRunner = n;
        int fastRunner = getNext(n);
        while (fastRunner != 1 && slowRunner != fastRunner) {
            slowRunner = getNext(slowRunner);
            fastRunner = getNext(getNext(fastRunner));
        }
        return fastRunner == 1;
    }

    public int getNext(int n) {
        int totalSum = 0;
        while (n > 0) {
            int d = n % 10;
            n = n / 10;
            totalSum += d * d;
        }
        return totalSum;
    }


    public boolean isHappy2(int n) {
        int re = n;
        HashSet<Integer> set = new HashSet<>();
        while (re != 1) {
            int a = re;
            re = 0;
            while (a != 0) {
                re += (a % 10) * (a % 10);
                a /= 10;
            }
//            System.out.printf("re: %d\n", re);
            if (set.contains(re)) return false;
            set.add(re);
        }
        return true;
    }


    /**
     * 201. 数字范围按位与
     * https://leetcode.cn/problems/bitwise-and-of-numbers-range/
     *
     * @param m
     * @param n
     * @return
     */
    public int rangeBitwiseAnd(int m, int n) {
        int shift = 0;
        // 找到公共前缀
        while (m < n) {
            m >>= 1;
            n >>= 1;
            ++shift;
        }
        return m << shift;
    }

    public int rangeBitwiseAnd2(int m, int n) {
        while (m < n) {
            // 抹去最右边的 1
            n = n & (n - 1);
        }
        return n;
    }

    private static final int M1 = 0x55555555; // 01010101010101010101010101010101
    private static final int M2 = 0x33333333; // 00110011001100110011001100110011
    private static final int M4 = 0x0f0f0f0f; // 00001111000011110000111100001111
    private static final int M8 = 0x00ff00ff; // 00000000111111110000000011111111

    /**
     * 190. 颠倒二进制位
     * https://leetcode.cn/problems/reverse-bits/solutions/685436/dian-dao-er-jin-zhi-wei-by-leetcode-solu-yhxz/
     *
     * @param n
     * @return
     */
    public int reverseBits(int n) {
        n = n >>> 1 & M1 | (n & M1) << 1;
        n = n >>> 2 & M2 | (n & M2) << 2;
        n = n >>> 4 & M4 | (n & M4) << 4;
        n = n >>> 8 & M8 | (n & M8) << 8;
        return n >>> 16 | n << 16;
    }

    public int reverseBits2(int n) {
        int res = 0;
        for (int i = 1; i <= 32; i++) {
            res |= (n & 1) << (32 - i);
            n = n >>> 1;
//            System.out.println(Integer.toBinaryString(res));
        }
        return res;
    }


    Map<Character, Integer> bin = new HashMap<Character, Integer>() {{
        put('A', 0);
        put('C', 1);
        put('G', 2);
        put('T', 3);
    }};

    public List<String> findRepeatedDnaSequences(String s) {
        int L = 10;
        Map<Integer, Integer> map = new HashMap<>();
        if (s.length() < L) {
            return Collections.emptyList();
        }
        List<String> res = new ArrayList<>();
        int n = s.length();
        int x = 0;
        for (int i = 0; i < L - 1; ++i) {
            x = (x << 2) | bin.get(s.charAt(i));
        }
        for (int i = 0; i <= n - L; i++) {
            x = ((x << 2) | bin.get(s.charAt(i + L - 1)));
            x &= ((1 << (L * 2)) - 1);
            int v = map.getOrDefault(x, 0) + 1;
            if (v == 2) {
                res.add(s.substring(i, i + L));
            }
            map.put(x, v);
        }
        return res;
    }

    public List<String> findRepeatedDnaSequences2(String s) {
        Map<String, Integer> map = new HashMap<>();
        if (s.length() < 10) {
            return Collections.emptyList();
        }
        List<String> res = new ArrayList<>();
        int n = s.length();
        for (int i = 10; i <= n; i++) {
            String s1 = s.substring(i - 10, i);
//            map.compute(s1, (k, v) -> v == null ? 1 : v + 1);
            int v = map.getOrDefault(s1, 1) + 1;
            if (v == 2) {
                res.add(s1);
            }
            map.put(s1, v);
        }
//        return map.entrySet().stream().filter(v -> v.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toList());
        return res;
    }


    public void reverseWords(char[] s) {
        reverseCharArr(s, 0, s.length - 1);
        int cur = 0;
        for (int i = 1; i < s.length; ++i) {
            if (s[i] == ' ') {
                reverseCharArr(s, cur, i - 1);
                cur = i + 1;
            }
        }
        if (cur < s.length - 1) {
            reverseCharArr(s, cur, s.length - 1);
        }
    }

    public void reverseCharArr(char[] s, int start, int end) {
        while (start < end) {
            char temp = s[start];
            s[start] = s[end];
            s[end] = temp;
            start++;
            end--;
        }
    }


    /**
     * 171. Excel 表列序号
     * https://leetcode.cn/problems/excel-sheet-column-number/submissions/662326362/
     *
     * @param columnTitle
     * @return
     */
    public int titleToNumber(String columnTitle) {
        if (columnTitle == null || columnTitle.isEmpty()) {
            return 0;
        }
        int ans = 0;
        long pow = 1;
        for (int i = columnTitle.length() - 1; i >= 0; i--) {
            char c = columnTitle.charAt(i);
            int num = (int) ((c - 'A' + 1) * pow);
            ans += num;
            pow *= 26;
        }
        return ans;
    }


    public String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();
        while (columnNumber > 0) {
            int a = (columnNumber - 1) % 26;
            ans.append((char) (a + 'A'));
            columnNumber = (columnNumber - a - 1) / 26;
        }
        return ans.reverse().toString();
    }

    public String fractionToDecimal(int numerator, int denominator) {
        boolean f = numerator < 0 ^ denominator < 0;
        long numeratorLong = Math.abs((long) numerator);
        long denominatorLong = Math.abs((long) denominator);
        if (numeratorLong % denominatorLong == 0) {
            return String.valueOf((long) numerator / (long) denominator);
        }

        long a = numeratorLong / denominatorLong;
        long mod = numeratorLong % denominatorLong;
        HashMap<Long, Integer> modList = new HashMap<>();
        StringBuilder r = new StringBuilder();
        int i = 0;
        while (mod != 0) {
            modList.put(mod, i++);
            mod *= 10;
            r.append(mod / denominatorLong);
            mod %= denominatorLong;
            if (modList.containsKey(mod)) {
                int ii = modList.get(mod);
                r.insert(ii, "(");
                r.append(")");
                break;
            }
        }
        return ((f) ? "-" : "") + a + "." + r;
    }

    /**
     * 165. 比较版本号
     * https://leetcode.cn/problems/compare-version-numbers/submissions/661950566/
     *
     * @param version1
     * @param version2
     * @return
     */
    public int compareVersion(String version1, String version2) {
        String[] split = version1.split("\\.");
        String[] split2 = version2.split("\\.");
        for (int i = 0; i < split.length || i < split2.length; i++) {
            int x = 0, y = 0;
            if (i < split.length) {
                x = Integer.parseInt(split[i]);
            }
            if (i < split2.length) {
                y = Integer.parseInt(split2[i]);
            }
            if (x != y) {
                return x - y > 0 ? 1 : -1;
            }
        }
        return 0;
    }


    /**
     * 161. 相隔为 1 的编辑距离
     * https://leetcode.cn/problems/one-edit-distance/submissions/661515165/
     *
     * @param s
     * @param t
     * @return
     */
    public boolean isOneEditDistance(String s, String t) {
        int ns = s.length();
        int nt = t.length();
        if (ns > nt) {
            return isOneEditDistance(t, s);
        }
        if (nt - ns > 1) {
            return false;
        }
        for (int i = 0; i < ns; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                if (ns == nt) {
                    return s.substring(i + 1).equals(t.substring(i + 1));
                } else {
                    return s.substring(i).equals(t.substring(i + 1));
                }
            }
        }
        return ns + 1 == nt;
    }

    /**
     * 159. 至多包含两个不同字符的最长子串
     * https://leetcode.cn/problems/longest-substring-with-at-most-two-distinct-characters/
     *
     * @param s
     * @return
     */
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int ans = 0;
        int idx = 0;
        Map<Character, Integer> map = new HashMap<>();
        LinkedList<Character> list = new LinkedList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (list.size() < 2 || list.contains(c)) {
                ans = Math.max(ans, i - idx + 1);
            } else {
                idx = map.get(list.removeFirst()) + 1;
                map.remove(c);
            }
            map.put(c, i);
            if (list.contains(c)) {
                list.removeFirstOccurrence(c);
            }
            list.add(c);
        }
        return ans;
    }


    public String reverseWords(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        List<String> list = Arrays.asList(s.trim().split("\\s+"));
        Collections.reverse(list);
        StringBuilder sb = new StringBuilder();
        return String.join(" ", list);
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        if (wordDict == null || wordDict.isEmpty()) {
            return false;
        }
        HashSet<String> set = new HashSet<>(wordDict);
        int len = s.length();
        boolean[] dp = new boolean[len + 1];
        dp[0] = true;
        for (int i = 1; i <= len; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[len];
    }


    /**
     * 131. 分割回文串(时间较长)
     * https://leetcode.cn/problems/palindrome-partitioning/
     *
     * @param s
     * @return
     */
    public List<List<String>> partition(String s) {
        if (s == null || s.isEmpty()) return new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();
        if (s.length() == 1) {
            List<String> t = new ArrayList<>();
            t.add(s);
            ans.add(t);
            return ans;
        }
        for (int i = 0; i < s.length(); i++) {
            String leftStr = s.substring(0, i + 1);
            if (s.charAt(0) != s.charAt(i) || !new StringBuilder(leftStr).reverse().toString().equals(leftStr)) {
                continue;
            }
            if (i == s.length() - 1) {
                List<String> left = new ArrayList<>();
                left.add(leftStr);
                ans.add(left);
                break;
            }
            String rightStr = s.substring(i + 1);
            List<List<String>> right = partition(rightStr);
            for (List<String> strings2 : right) {
                strings2.add(0, leftStr);
                ans.add(strings2);
            }
        }
        return ans;
    }

    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        long sum = 0;
        for (int i = num1.length() - 1; i >= 0; i--) {
            int n1 = num1.charAt(i) - '0';
            int nn1 = num1.length() - 1 - i;
            for (int j = num2.length() - 1; j >= 0; j--) {
                int n2 = num2.charAt(j) - '0';
                int nn2 = num2.length() - 1 - j;
                sum += (long) ((long) n1 * n2 * Math.pow(10, nn1) * Math.pow(10, nn2));
            }
        }
        return String.valueOf(sum);
    }


    public boolean isPalindrome1(String s) {
        if (s.length() <= 1) {
            return true;
        }
        int start = 0;
        int end = s.length() - 1;
        while (start < end) {
            char c1 = s.charAt(start);
            if (!Character.isLetterOrDigit(c1)) {
                start++;
                continue;
            }
            char c2 = s.charAt(end);
            if (!Character.isLetterOrDigit(c2)) {
                end--;
                continue;
            }
            if (Character.toLowerCase(c1) != Character.toLowerCase(c2)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length(), m = s2.length(), t = s3.length();
        if (n + m != t) {
            return false;
        }
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                int p = i + j - 1;
                if (i > 0) {
                    dp[i][j] = dp[i][j] || (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(p));
                }
                if (j > 0) {
                    dp[i][j] = dp[i][j] || (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(p));
                }

            }
        }
        return dp[n][m];
    }


    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        restoreIpAddresses(s, 0, temp, ans);
        return ans;
    }

    public void restoreIpAddresses(String s, int i, List<String> temp, List<String> ans) {
        if (temp.size() == 4) {
            if (i >= s.length()) {
                ans.add(temp.stream().collect(Collectors.joining(".")));
            }
            return;
        }
        if (i >= s.length()) {
            return;
        }
        temp.add(s.charAt(i) + "");
        restoreIpAddresses(s, i + 1, temp, ans);
        temp.remove(temp.size() - 1);
        if (s.charAt(i) != '0' && i < s.length() - 1) {
            temp.add(s.substring(i, i + 2));
            restoreIpAddresses(s, i + 2, temp, ans);
            temp.remove(temp.size() - 1);
        }
        if (s.charAt(i) != '0' && i < s.length() - 2 && s.substring(i, i + 3).compareTo("255") <= 0) {
            temp.add(s.substring(i, i + 3));
            restoreIpAddresses(s, i + 3, temp, ans);
            temp.remove(temp.size() - 1);
        }
    }

    public int numDecodings(String s) {
        int n = s.length();
        int a1 = 0, a2 = 1, a3 = 0;
        for (int i = 0; i < n; i++) {
            a3 = 0;
            if (s.charAt(i) != '0') {
                a3 += a2;
            }
            if (i > 0 && s.charAt(i - 1) != '0' && s.substring(i - 1, i + 1).compareTo("26") <= 0) {
                a3 += a1;
            }
            a1 = a2;
            a2 = a3;
        }
        return a3;
    }

    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        if (m == 0 || n == 0) {
            return m + n;
        }
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int i = 0; i <= n; i++) {
            dp[0][i] = i;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // A插入
                    int left = dp[i][j - 1];
                    // A删除
                    int down = dp[i - 1][j];
                    // 替换
                    int leftDown = dp[i - 1][j - 1];
                    dp[i][j] = Math.min(Math.min(left, down), leftDown) + 1;
                }
            }
        }
        return dp[m][n];

    }

    public String simplifyPath(String path) {
        String[] split = path.split("/");
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < split.length; i++) {
            if (split[i].equals("..")) {
                if (!ans.isEmpty()) {
                    ans.remove(ans.size() - 1);
                }
                continue;
            } else if (split[i].equals("") || split[i].equals(".")) {
                continue;
            }
            ans.add(split[i]);
        }
        return "/" + ans.stream().collect(Collectors.joining("/"));
    }


    public int mySqrt(int x) {
        int l = 0, r = x, ans = -1;
        while (l <= r) {
            int mid = (r - l) / 2 + l;
            if ((long) mid * mid <= x) {
                l = mid + 1;
                ans = mid;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    public int mySqrt1(int x) {
        if (x == 0) {
            return 0;
        }
        int ans = (int) Math.exp(0.5 * Math.log(x));
        return (long) (ans + 1) * (ans + 1) <= x ? ans + 1 : ans;
    }


    public String addBinary(String a, String b) {
        if (a == null || a.length() == 0) {
            return b;
        }
        if (b == null || b.length() == 0) {
            return a;
        }
        StringBuilder ans = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, flag = 0;
        while (i >= 0 || j >= 0) {
            int cur = flag;
            cur += i >= 0 ? a.charAt(i--) - '0' : 0;
            cur += j >= 0 ? b.charAt(j--) - '0' : 0;
            flag = cur / 2;
            ans.append(cur % 2);
        }
        if (flag == 1) {
            ans.append(1);
        }
        return ans.reverse().toString();
    }


    public int[] plusOne(int[] digits) {
        int flag = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] == 9) {
                digits[i] = 0;
                flag = 1;
            } else {
                digits[i] += flag;
                return digits;
            }
        }
//        if (flag == 1) {
//         int [] ans =  new int[digits.length +1];
//         ans[0] = flag;
//         System.arraycopy(digits, 0, ans, 1, digits.length);
//         return ans;
//        }
        // 跳出for循环就是全部为9的情况，那么结果就是高位为1，其他全部为0
        int[] ans = new int[digits.length + 1];
        ans[0] = 1;
        return ans;
    }

    public int lengthOfLastWord(String s) {
        int cur = s.length() - 1;
        while (s.charAt(cur) == ' ') {
            cur--;
        }
        int ans = 0;
        while (cur >= 0 && s.charAt(cur--) != ' ') {
            ans++;
        }
        return ans;
    }


    public List<String> generateParenthesis(int n) {
        ArrayList<String> ans = new ArrayList<>();
        String cur = "";
        generate(ans, cur, 0, 0, n);
        return ans;
    }

    public void generate(List<String> ans, String cur, int open, int close, int max) {
        if (cur.length() == max * 2) {
            ans.add(cur);
            return;
        }
        if (open < max) {
            generate(ans, cur + "(", open + 1, close, max);
        }
        if (close < open) {
            generate(ans, cur + ")", open, close + 1, max);
        }
    }


    Map<Character, Character> pairs = new HashMap<Character, Character>() {{
        put(')', '(');
        put(']', '[');
        put('}', '{');
    }};

    public boolean isValid(String s) {
        Deque<Character> stack = new LinkedList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            Character c1 = pairs.get(c);
            if (c1 == null) {
                stack.push(c);
                continue;
            }
            if (stack.isEmpty() || stack.pop() != c1) {
                return false;
            }
        }
        return stack.isEmpty();
    }


    static final String[] map = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if (digits == null || digits.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> result = new ArrayList<>();
        for (int i = digits.length() - 1; i >= 0; i--) {
            String s = map[digits.charAt(i) - '0'];
            int size = result.size();
            List<String> curList = new ArrayList<>();
            for (int j = 0; j < s.length(); j++) {
                char c = s.charAt(j);
                if (size == 0) {
                    curList.add(c + "");
                    continue;
                }
                for (String subResult : result) {
                    String s1 = c + subResult;
                    curList.add(s1);
                }
            }
            result = curList;
        }
        return result;
    }


    Map<Character, Integer> symbolValues = new HashMap<Character, Integer>() {{
        put('I', 1);
        put('V', 5);
        put('X', 10);
        put('L', 50);
        put('C', 100);
        put('D', 500);
        put('M', 1000);
    }};

    public int romanToInt(String s) {
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            int value = symbolValues.get(s.charAt(i));
            if (i < s.length() - 1 && symbolValues.get(s.charAt(i + 1)) > value) {
                ans -= value;
            } else {
                ans += value;
            }
        }

        int ansure;
        return ans;
    }

    public String intToRoman(int num) {
        StringBuilder ans = new StringBuilder();
        while (num >= 1000) {
            num -= 1000;
            ans.append('M');
        }
        if (num >= 900) {
            num -= 900;
            ans.append("CM");
        }
        if (num >= 500) {
            num -= 500;
            ans.append('D');
        }
        if (num >= 400) {
            num -= 400;
            ans.append("CD");
        }
        while (num >= 100) {
            num -= 100;
            ans.append('C');
        }
        if (num >= 90) {
            num -= 90;
            ans.append("XC");
        }
        if (num >= 50) {
            num -= 50;
            ans.append('L');
        }
        if (num >= 40) {
            num -= 40;
            ans.append("XL");
        }
        while (num >= 10) {
            num -= 10;
            ans.append('X');
        }
        if (num >= 9) {
            num -= 9;
            ans.append("IX");
        }
        if (num >= 5) {
            num -= 5;
            ans.append('V');
        }
        if (num >= 4) {
            num -= 4;
            ans.append("IV");
        }
        while (num >= 1) {
            num -= 1;
            ans.append('I');
        }
        return ans.toString();
    }

    public int maxArea(int[] height) {
        int ans = 0;
        int left = 0, right = height.length - 1;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            ans = Math.max(ans, area);
            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return ans;
    }

    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reversed = 0;
        while (x > reversed) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return x == reversed || x == reversed / 10;
    }

    public int myAtoi(String s) {
        s = s.trim();
        char flag = ' ';
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c == '-' || c == '+') && (sb.length() != 0 || flag == '+')) {
                break;
            } else if (c == ' ' && s.length() == 0) {
                continue;
            } else if ((c != '-' && c != '+') && (c < '0' || c > '9')) {
                break;
            }
            if (c == '0' && (sb.length() == 0 || (sb.length() == 1 && (sb.charAt(0) == '-' || sb.charAt(0) == '+')))) {
                flag = '+';
                continue;
            }
            sb.append(c);
            if (sb.length() > 12) {
                break;
            }
        }
        if (sb.length() == 0 || sb.toString().equals("-") || sb.toString().equals("+")) {
            return 0;
        }
        long ans = Long.parseLong(sb.toString());
        if (ans > Integer.MAX_VALUE) {
            ans = Integer.MAX_VALUE;
        }
        if (ans < Integer.MIN_VALUE) {
            ans = Integer.MIN_VALUE;
        }
        return (int) ans;
    }

    public int reverse(int x) {
        if (x > Integer.MAX_VALUE || x < Integer.MIN_VALUE) return 0;
        long sum = 0;
        int c = Math.abs(x);
        while (c != 0) {
            sum = sum * 10 + c % 10;
            c = c / 10;
        }
        sum = x > 0 ? sum : sum * -1;
        return (sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE) ? 0 : (int) sum;
    }


    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }
        StringBuilder[] sbs = new StringBuilder[numRows];
        sbs[0] = new StringBuilder(s.length());
        int t = 0;
        int flag = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (sbs[t] == null) {
                sbs[t] = new StringBuilder();
            }
            sbs[t].append(c);
            if (t == 0 || t == numRows - 1) {
                flag = -1 * flag;
            }
            t += flag;
        }
        for (int i = 1; i < sbs.length; i++) {
            sbs[0].append(sbs[i] == null ? "" : sbs[i]);
        }
        return sbs[0].toString();
    }

    /**
     * 验证回文串
     * https://leetcode.cn/problems/valid-palindrome/
     *
     * @param s
     * @return
     */
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
                i++;
            }
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            }
            if (i < j && Character.toLowerCase(s.charAt(i)) != Character.toLowerCase((s.charAt(j)))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}

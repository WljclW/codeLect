package leecode_exer;

/**
 * hot100 模板————使用时复制一份！！！！！！！
 */

import leecode_Debug.top100.ListNode;
import leecode_Debug.top100.TreeNode;

import java.util.*;

/**
 学习：
     199. 二叉树的右视图，"熟悉官方解"、105. 从前序与中序遍历序列构造二叉树 的迭代方法、236.二叉树最近公共祖先 的非递归方法、
     114. 二叉树展开为链表的 递归写法、207. 课程表 的深度优先搜索的写法、75. 颜色分类 看看官方解的其他写法、
     51. N 皇后（学习最优解）、49. 字母异位词分组（最优解）、438. 找到字符串中所有字母异位词（最优解）、
     295. 数据流的中位数 更高效的写法，不使用“南辕北辙”的想法、
 err：994. 腐烂的橘子、75. 颜色分类（for循环的写法不熟）、322. 零钱兑换 （写了很多个不同的版本，见文件 _01completeBag）
     347. 前 K 个高频元素、108. 将有序数组转换为二叉搜索树（迭代法一直不会写）、215. 数组中的第K个最大元素
     20. 有效的括号（虽然简单题，但是经常错。主要是for内部的if-else逻辑不清晰）、153 的两种写法、
     84. 柱状图中最大的矩形、438. 找到字符串中所有字母异位词（最优解）、138. 随机链表的复制（经常错）、124. 二叉树中的最大路径和
     101. 对称二叉树 迭代法、437. 路径总和 III（经常错）、131. 分割回文串
 不熟：279. 完全平方数、148. 排序链表、
 */
public class hot100_template_0803 {
    /*
    1. 两数之和
    给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。

    你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。

    你可以按任意顺序返回答案。
     */
//    public int[] twoSum(int[] nums, int target) {
//
//    }

    /*
    49. 字母异位词分组
给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
     */
//    public List<List<String>> groupAnagrams(String[] strs) {
//
//    }

    /*
    128. 最长连续序列
给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。

请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
     */
//    public int longestConsecutive(int[] nums) {
//
//    }


    /*
    283. 移动零
给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。

请注意 ，必须在不复制数组的情况下原地对数组进行操作。
     */
//    public void moveZeroes(int[] nums) {
//
//    }


    /*
    438. 找到字符串中所有字母异位词
给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
     */
//    public List<Integer> findAnagrams(String s, String p) {
//
//    }

    /*
    76. 最小覆盖子串
给定两个字符串 s 和 t，长度分别是 m 和 n，返回 s 中的 最短窗口 子串，使得该子串包含 t 中的每一个字符（包括重复字符）。如果没有这样的子串，返回空字符串 ""。

测试用例保证答案唯一。
     */
//    public String minWindow(String s, String t) {
//
//    }

    /*
    41. 缺失的第一个正数
给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。

请你实现时间复杂度为 O(n) 并且只使用常数级别额外空间的解决方案。
     */
//    public int firstMissingPositive(int[] nums) {
//        for (int i = 0; i < nums.length; i++) {
//            int cur = Math.abs(nums[i]);
//            if (cur>0&&cur<=nums.length&&nums[cur-1]!=cur){
//                nums[nums[i]-1] *= -1;
//            }
//        }
//    }

    /*
    54. 螺旋矩阵
给你一个 m 行 n 列的矩阵 matrix ，请按照 顺时针螺旋顺序 ，返回矩阵中的所有元素。
     */
//    public List<Integer> spiralOrder(int[][] matrix) {
//
//    }

    /*
    2. 两数相加
给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。

请你将两个数相加，并以相同形式返回一个表示和的链表。

你可以假设除了数字 0 之外，这两个数都不会以 0 开头。
     */
//    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//
//    }



    /*
    148. 排序链表
给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。
     */
//    public ListNode sortList(ListNode head) {
//
//    }

    /*
    94. 二叉树的中序遍历
给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
     */
//    public List<Integer> inorderTraversal(TreeNode root) {
//
//    }


    /*
    104. 二叉树的最大深度
给定一个二叉树 root ，返回其最大深度。

二叉树的 最大深度 是指从根节点到最远叶子节点的最长路径上的节点数。
     */
//    public int maxDepth(TreeNode root) {
//
//    }

    /*
    543. 二叉树的直径
给你一棵二叉树的根节点，返回该树的 直径 。

二叉树的 直径 是指树中任意两个节点之间最长路径的 长度 。这条路径可能经过也可能不经过根节点 root 。

两节点之间路径的 长度 由它们之间边数表示。
     */
    int resDiameterOfBinaryTree = 0;
//    public int diameterOfBinaryTree(TreeNode root) {
//        dfs1(root);
//        return resDiameterOfBinaryTree;
//    }
//
//    private int dfs1(TreeNode root) {
//        if (root==null) return 0;
//
//    }

    /*
    98. 验证二叉搜索树
给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。

有效 二叉搜索树定义如下：

节点的左子树只包含 严格小于 当前节点的数。
节点的右子树只包含 严格大于 当前节点的数。
所有左子树和右子树自身必须也是二叉搜索树。
     */
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root,null,null);
    }

    private boolean isValidBST(TreeNode root, Integer min, Integer max) {
        if (root==null) return true;
        if (min!=null&&root.val<=min) return false;
        if (max!=null&&root.val>=max) return false;
        return isValidBST(root.left,min,root.val)&&
                isValidBST(root.right,root.val,max);
    }

//    public boolean isValidBST_(TreeNode root) {
//
//    }


    /*
    199. 二叉树的右视图
给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
     */
//    public List<Integer> rightSideView(TreeNode root) {
//
//    }


    /*
    114. 二叉树展开为链表
给你二叉树的根结点 root ，请你将它展开为一个单链表：

展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
展开后的单链表应该与二叉树 先序遍历 顺序相同。
     */
//    public void flatten(TreeNode root) {
//
//    }


    /*
    437. 路径总和 III
给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。

路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。
     */
//    public int pathSum(TreeNode root, int targetSum) {
//
//    }


    /*
    236. 二叉树的最近公共祖先
给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。

百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
     */
//    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//
//    }


    /*
    124. 二叉树中的最大路径和
二叉树中的 路径 被定义为一条节点序列，序列中每对相邻节点之间都存在一条边。同一个节点在一条路径序列中 至多出现一次 。该路径 至少包含一个 节点，且不一定经过根节点。

路径和 是路径中各节点值的总和。

给你一个二叉树的根节点 root ，返回其 最大路径和 。
     */
//    public int maxPathSum(TreeNode root) {
//
//    }


    /*
    200. 岛屿数量
给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。

岛屿总是被水包围，并且每座岛屿只能由水平方向和/或竖直方向上相邻的陆地连接形成。

此外，你可以假设该网格的四条边均被水包围。
     */
//    public int numIslands(char[][] grid) {
//
//    }



    /*
    994. 腐烂的橘子
在给定的 m x n 网格 grid 中，每个单元格可以有以下三个值之一：

值 0 代表空单元格；
值 1 代表新鲜橘子；
值 2 代表腐烂的橘子。
每分钟，腐烂的橘子 周围 4 个方向上相邻 的新鲜橘子都会腐烂。

返回 直到单元格中没有新鲜橘子为止所必须经过的最小分钟数。如果不可能，返回 -1 。
     */
//    public int orangesRotting(int[][] grid) {
//
//    }


    /*
    46. 全排列
给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。
     */
//    public List<List<Integer>> permute(int[] nums) {
//
//    }


    /*
    78. 子集
给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。

解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。
     */
//    public List<List<Integer>> subsets(int[] nums) {
//
//    }


    /*
    17. 电话号码的字母组合
给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。

给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。
     */
//    public List<String> letterCombinations(String digits) {}


    /*
    79. 单词搜索
给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。

单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。
     */
//    public boolean exist(char[][] board, String word) {
//
//    }


    /*
    131. 分割回文串
给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。
     */
//    public List<List<String>> partition(String s) {
//
//    }



    /*
    51. N 皇后
按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。

n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。

每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。
     */
//    public List<List<String>> solveNQueens(int n) {
//
//    }


    /*
    739. 每日温度
给定一个整数数组 temperatures ，表示每天的温度，返回一个数组 answer ，其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。如果气温在这之后都不会升高，请在该位置用 0 来代替。
     */
//    public int[] dailyTemperatures(int[] temperatures) {
//
//    }

    /*
    121. 买卖股票的最佳时机
给定一个数组 prices ，它的第 i 个元素 prices[i] 表示一支给定股票第 i 天的价格。

你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一个算法来计算你所能获取的最大利润。

返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。
     */
//    public int maxProfit(int[] prices) {
//
//    }


    /*
    70. 爬楼梯
假设你正在爬楼梯。需要 n 阶你才能到达楼顶。

每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
     */
//    public int climbStairs(int n) {
//
//    }


    /*
    118. 杨辉三角
给定一个非负整数 numRows，生成「杨辉三角」的前 numRows 行。

在「杨辉三角」中，每个数是它左上方和右上方的数的和。

输入: numRows = 5
输出: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
     */
//    public List<List<Integer>> generate(int numRows) {
//
//    }


    /*
    198. 打家劫舍
你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。

给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。
     */
//    public int rob(int[] nums) {
//
//    }


    /*
    279. 完全平方数
给你一个整数 n ，返回 和为 n 的完全平方数的最少数量 。

完全平方数 是一个整数，其值等于另一个整数的平方；换句话说，其值等于一个整数自乘的积。例如，1、4、9 和 16 都是完全平方数，而 3 和 11 不是。
     */
//    public int numSquares(int n) {
//
//    }

    /*
    62. 不同路径
一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。

机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish” ）。

问总共有多少条不同的路径？
     */
//    public int uniquePaths(int m, int n) {
//
//    }


    /*
    64. 最小路径和
给定一个包含非负整数的 m x n 网格 grid ，请找出一条从左上角到右下角的路径，使得路径上的数字总和为最小。

说明：每次只能向下或者向右移动一步。
     */
//    public int minPathSum(int[][] grid) {
//
//    }


    /*
    5. 最长回文子串
给你一个字符串 s，找到 s 中最长的 回文 子串。
     */
//    public String longestPalindrome(String s) {
//
//    }


    /*
    1143. 最长公共子序列
给定两个字符串 text1 和 text2，返回这两个字符串的最长 公共子序列 的长度。如果不存在 公共子序列 ，返回 0 。

一个字符串的 子序列 是指这样一个新的字符串：它是由原字符串在不改变字符的相对顺序的情况下删除某些字符（也可以不删除任何字符）后组成的新字符串。

例如，"ace" 是 "abcde" 的子序列，但 "aec" 不是 "abcde" 的子序列。
两个字符串的 公共子序列 是这两个字符串所共同拥有的子序列。
     */
//    public int longestCommonSubsequence(String text1, String text2) {
//
//    }


    /*
    72. 编辑距离
给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数  。

你可以对一个单词进行如下三种操作：

插入一个字符
删除一个字符
替换一个字符
     */
//    public int minDistance(String word1, String word2) {
//
//    }
}

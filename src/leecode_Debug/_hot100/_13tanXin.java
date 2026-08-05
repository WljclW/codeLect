package leecode_Debug._hot100;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.IntStream;

/**45.763*/
public class _13tanXin {
    /* 121. 买卖股票的最佳时机
    * 给定一个数组 prices ，它的第 i 个元素 prices[i] 表示一支给定股票第 i 天的价格。
        你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一
        个算法来计算你所能获取的最大利润。
      返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。
    * */
    /**关键的点：
     *     1.“每次判断更新最小值”：原因是，假设当前的位置i是目前遍历到的位置也是最小值m，遍历i位置之前遇到的
     *  最小值是n。因此基于前面的假设有m<n。那么对于未来的任何一天，从m买入肯定有更大的利润，因为m和n是买入
     *  的价格，相当于成本
     *     2.“贪心”贪的是什么？贪的是遇到的最小值。认为更小的成本对于同样的卖出价会有更高的利润。
     *     3.综上每到一个位置先更新遇到的最小值。结果有两种可能：
     *          3.1如果现在的值比当前标记的最小值minPrice 还小，就更新minPrice。并且当前位置获得的利润是0；
     *          3.2如果现在的值比当前标记的最小值minPrice 大，就不更新minPrice。并且当前位置获得的利润=当前
     *     索引的价格-minPrice*/
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxpro = 0;
        for (int i = 1; i < prices.length; i++) {
            minPrice = Math.min(minPrice, prices[i]); /*每一个位置先更新最小值，对于未来的某个位置可以获得更多的位置*/
            maxpro = Math.max(prices[i] - minPrice, maxpro); /*遍历到每一个位置的决策*/
        }
        return maxpro;  //利润最小是0，大不了不买。。其实把maxpro初始值设置为0就可以了
    }


    /*
    * 55.
    * 给你一个非负整数数组 nums ，你最初位于数组的 第一个下标 。数组中的每个元素代表你在
    * 该位置可以跳跃的最大长度。
        判断你是否能够到达最后一个下标，如果可以，返回 true ；否则，返回 false 。
    * */
    /**
     【推荐的写法】
            1. while循环的写法见 canJump————【注】凡是用到while循环的时候，要注意在循环内部更新循环变量
            2. for循环的写法见 canJump_for_2
     */
    /**1. "能不能到最后一个下标"只是看能走的最远距离，用一个变量标识能到的最远距离
     * 2. "贪心"贪的是什么？？是当前走过的位置，决定了最远能到达多远*/
    public boolean canJump(int[] nums) {
        int cur = 0; //表示当前研究到的索引
        int bound = 0; //表示 最远可以到达的边界。【注意】这里bound的值是下标，而不是真正的长度，因此判断的时候应该是和"nums.length-1"比较
        while(cur<=bound){ /*只要当前到达的位置 没有越界(没有超过当前情况下最远可以去的地方)就循环逻辑*/
            int now = nums[cur]; //表示当前的位置最多走几步
            bound = Math.max(bound,cur+now); //更新可以到达的最远边界
            cur++;
            if(bound>= nums.length-1) return true;  /**err(多次错)：bound是索引，因此达到“nums.length-1”就可以*/
        }
        return false; //出了循环说明bound没有到数组末尾，但是不能再走了，因为cur已经超出能走的边界了
    }

    //for循环的写法1
    public boolean canJump_for(int[] nums) {
        int bound = 0;
        for (int i=0;i<nums.length;i++){
            /**err：这句话必须写在if中，保证位置i是有效的*/
//            bound = Math.max(bound, i + nums[i]);
            if (i <= bound) {
                bound = Math.max(bound, i + nums[i]);
                if (bound >= nums.length - 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean canJump_for_2(int[] nums) {
        int right = 0;
        /**i满足什么条件：（1）小于 nums.length；（2）不超过当前能到的最远边界————即right。。。直接把这些条件
         写在for循环的条件中
         */
        for (int i = 0; i < nums.length && i <= right; i++) {
            right = Math.max(i + nums[i], right);
            if (right >= nums.length - 1) return true;
        }
        return false;
    }


    /*45.跳跃游戏 II
    * 给定一个长度为 n 的 0 索引整数数组 nums。初始位置为 nums[0]。
    每个元素 nums[i] 表示从索引 i 向后跳转的最大长度。换句话说，如果你在 nums[i] 处，你
    * 可以跳转到任意 nums[i + j] 处:
    0 <= j <= nums[i]
    i + j < n
    返回到达 nums[n - 1] 的最小跳跃次数。生成的测试用例可以到达 nums[n - 1]。
    * */
    /**
     * 【建议的解法】 这个题用 for循环 写比较好
     * 【🔺注意】
     *    1. 这个题的for循环很特殊，i范围[0,nums.length-2]！！为什么？？
     *      题目中说了，生成的用例可以到nums[n-1]，即肯定能到达最后一个元素，也就是说当i==nums.length-1的时候，
     *      maxPostion也一定是nums.length-1，满足for循环中的if条件，因此要注意i<nums.length-1。否则进入到if后，
     *      step就多加了1.
     *      【补充】其实i的范围也能向平时一样写成”for (int i=0;i<nums.length;i++)“。具体的实现可以参
     *          考：https://programmercarl.com/0045.%E8%B7%B3%E8%B7%83%E6%B8%B8%E6%88%8FII.html#%E6%80%9D%E8%B7%AF
     * 【关键】关键在于搞清楚什么时候让步数+1————即搞清楚bound、maxPosition的含义是什么
     *      参数bound：表示当前这一步能到达的最远距离；
     *      参数maxPoaition：表示目前实际上能到达的最远距离————业绩下一次bound将要更新的目标值
     * */
    public int jump(int[] nums) {
        int step = 0; //到当前的位置跳了多少步
        int bound = 0;  //当前的这一跳能到的边界是哪里。最开始的时候边界就是0
        int maxPosition = 0; //下一次最远能跳到哪里————在这次的可达范围研究时，更新下一次最远能跳到的位置

        /*遍历所有位置，每到一个位置先更新一下最远能到的位置；如果i来到了边界，就更新边界为maxPosition，就是
        * 下一跳的边界，此时就需要增加一步*/
        for (int i=0;i<nums.length-1;i++){ /**err：注意这里只能遍历到nums.length-2，否则得出的结果会多1。。。。因为一定能跳到最后一个位置，跳到了就结束了否则step就会比结果多1！！！跳到最后一个位置就不用再跳了*/
            maxPosition = Math.max(maxPosition,i+nums[i]); //每到一个位置，根据"从这个位置跳，最远能到哪里"更新最远的可达边界来更新全局的最远可达边界
            if (i==bound){ //一旦来到边界，step++ 并且 更新下一次能到的最远距离
                step++;
                bound = maxPosition;
            }
        }
        return step;
    }

    /*while循环的写法*/
    public int jump_(int[] nums) {
        int right = 0,bound =0;
        int cur = 0,step = 0;
        while (cur<nums.length-1){ /***/
            right = Math.max(right,cur+nums[cur]);
            if (cur==bound){
                step++;
                bound = right;
            }
            cur++; /**err：如果忘记更新cur，用例报错：超出运行时间*/
        }
        return step;
    }

    /*763.
    * 给你一个字符串 s 。我们要把这个字符串划分为尽可能多的片段，同一字母最多出现在一个片
    * 段中。例如，字符串 "ababcc" 能够被分为 ["abab", "cc"]，但类似 ["aba", "bcc"] 或
    * ["ab", "ab", "cc"] 的划分是非法的。
        注意，划分结果需要满足：将所有划分结果按顺序连接，得到的字符串仍然是 s 。
        返回一个表示每个字符串片段的长度的列表。
    * */
    /**
     * 思路：官方解、灵茶山艾
     * 【解题步骤】：
     *    1."flags数组"记录每个字母出现的最后的位置
     *    2.从左开始遍历字符串，每次到一个新的位置先更新end标记。
     *      “依次遍历更新窗口内所有字符的最后位置变量，如果当前遍历到的位置能匹配上当前这组的‘最后位置’说明
     *      就是一个合格的子串”，此时将长度添加到结果集中
     * 【建议】建议使用下面的写法 partitionLabels 或者 partitionLabels2.
     * 【细节】partitionLabels3中解释了left初始化为0和-1的区别————最根本的区别在于left初始化为0表示左闭右
     *      闭区间，因此这一段的长度就是cur-left+1；但是left初始化为-1表示是左开右闭区间，此时这一段的长度
     *      就是cur-left。带来代码的区别体现在：
     *          ①left初始值的不同；②找到一个区间时，计算长度的表达式不同；③每遭到一个区间时，下一个区间
     *      的left值取的不同(如果是闭区间，left取下一个区间的第一个元素；如果是左开右闭区间，left取得是
     *      当前区间的最后一个元素)
     * */
    // 763的写法1
    public List<Integer> partitionLabels(String s) {
        ArrayList<Integer> res = new ArrayList<>(); //记录结果

        /*step1：记录每一个字符最后出现的位置*/
        int[] flags = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            flags[c - 'a'] = i;
        }

        /*step2：循环遍历，求满足要求的子串*/
        int start = 0 /*start 代表当前组的左边界（包含该位置）*/, end = flags[s.charAt(0) - 'a']; /*end 代表当前组的右边界（包含该位置）。end初始化为0也没问题。*/
        for (int i = 0; i < s.length(); i++) {
            //每次到一个位置，先根据这个字符更新end的值。（end标记当前窗口内字符出现的右边界 这个信息）
            end = Math.max(flags[s.charAt(i) - 'a'], end);
            //如果当前位置i 来到 边界位置i。则产生一个区间，将长度添加进res
            if (i == end) {
                res.add(end - start + 1);
                start = i+1; //更新start的值。下一组的第一个位置就是 i+1，因此 start = i+1
            }
        }
        return res;
    }


    //763的写法2.
    public List<Integer> partitionLabels2(String s) {
        LinkedList<Integer> res = new LinkedList<>();
        int[] flags = new int[26];
        for (int i=0;i<s.length();i++){
            char c = s.charAt(i);
            flags[c-'a'] = i;
        }

        int start =0,end = 0; /*分别表示当前所研究划分的左边界、右边界(包括左右边界位置)*/
        int cur = 0; //表示当前研究到的位置
        while(cur<s.length()){
            /**    每到一个位置做三件事：①首先更新右边界end；②判断是不是形成一个合理的解；③更新cur指针研究
             * 下一个位置*/
            char c = s.charAt(cur);
            end = Math.max(end,flags[c-'a']); //①更新end边界
            if (cur==end){ //②到最后一个字符的时候必然会进入到这个if(最后一段区间的边界必然就是s的长度)，因为if外面不用额外添加剩余区间了
                res.add(end-start+1);
                start = end+1;
            }
            cur++; /**err：while循环注意再循环内更新循环便利*/ //③更新cur指针来到下一个位置
        }
        return res;
    }

    public List<Integer> partitionLabels3(String s) {
        int[] flag = new int[26];
        for (int i = 0; i < s.length(); i++) {
            flag[s.charAt(i)-'a'] = i;
        }

        LinkedList<Integer> res = new LinkedList<>();
        int left = 0,cur = 0; //这种写法是包括left并且包括cur，因此这段的元素数量：cur-left+1
//        int left = -1,cur = 0; //区别1：这种写法不包括left但是包含cur，因此这段的元素数量：cur-left
        int bound = 0;
        while(cur<s.length()){
            bound = Math.max(bound,flag[s.charAt(cur)-'a']);
            if (cur==bound){
                res.add(cur-left+1);
//                res.add(cur-left); //区别2：计算长度的表达式不同
                left = bound+1; //下一组的数是从bound+1开始的，因为left初始化为0，表示闭区间！所以下一组的left是bound+1
//                left = bound; //区别3：下一组的数是从bound+1开始的，因为left初始化为-1，表示左开右闭！所以下一组的left是bound
            }
            cur++;
        }
        return res;

    }


    public static void main(String[] args) {
        _13tanXin curClass = new _13tanXin();
        System.out.println(curClass.partitionLabels2("dsadssbtyb"));

        curClass.canJump_for(new int[]{3,2,1,0,4});
    }
}

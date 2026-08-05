package leecode_Debug._hot100;

import java.util.Arrays;

/**
 * 25.4.22
 * */
public class _16tricks {
    /*136.
    * 给你一个 非空 整数数组 nums ，除了某个元素只出现一次以外，其余每个元素均
    * 出现两次。找出那个只出现了一次的元素。
    你必须设计并实现线性时间复杂度的算法来解决此问题，且该算法只使用常量额外空间。*/
    public int singleNumber(int[] nums) {
        int res = 0; /**err：这个题res只能初始化为0，因为其他数可能在数组中出现过，res初始化为其他数可能出错*/
        for (int i:nums){
            res ^= i;
        }
        return res;
    }

    /*169.
    题解：https://leetcode.cn/problems/majority-element/solutions/2362000/169-duo-shu-yuan-su-mo-er-tou-piao-qing-ledrh/
    * 给定一个大小为 n 的数组 nums ，返回其中的多数元素。多数元素是指在数组中出现
    * 次数 大于 ⌊ n/2 ⌋ 的元素。
    你可以假设数组是非空的，并且给定的数组总是存在多数元素。*/
    /**
     * 整体的思想：
     *      假设数组中的数进行投票，每一个数都投给自己一票，不是自己的话就-1，则最终多数元素的票数绝对是正值。
     * 解题关键：
     *      每一次碰到票数是0，就更新标记值（候选值，更新为现在研究的数），然后针对这个数投票。。思考：这里为
     *  什么需要更新？每一次 total 变为0的时候，说明前面的数相互抵消了，多数元素在剩下的数据中找
     */
    public int majorityElement(int[] nums) {
        int total = 0; //标记当前的票数
        int flag = -1; //标记值，初始值无所谓
        for (int i : nums) {
            if (total == 0) { //如果票数为0，就先更新标记值。。。total每次到0，说明一部分数已经抵消掉了
                flag = i;
            }
            total = flag == i ? total + 1 : total - 1; //票数不为0则投票，只要不是标记值，票数-1
        }
        return flag;
    }

    /*75. 颜色分类
    * 给定一个包含红色、白色和蓝色、共 n 个元素的数组 nums ，原地 对它们进行排序，使
    * 得相同颜色的元素相邻，并按照红色、白色、蓝色顺序排列。
    我们使用整数 0、 1 和 2 分别表示红色、白色和蓝色。
    必须在不使用库内置的 sort 函数的情况下解决这个问题。*/
    /**
     【建议的解法】建议使用 sortColors_while，while的写法比较熟
     1. 【注意】cur位置小于1的时候，left和cur指针都需要++。。。否则会报错，如下：
           输入
            nums =
            [2,0,2,1,1,0]
            输出
            [1,1,2,2,0,0]
            预期结果
            [0,0,1,1,2,2]
     2. 下面的写法是三指针的写法？？这种写法要使用 while循环，使用 for循环 目前没有找到合适的写法。
     3. 官方解法有给出其他的写法，可理解理解
    * */
    /*写法1：while循环的写法*/
    public void sortColors_while(int[] nums) {
        int left = 0, right = nums.length - 1;
        int cur = 0;
        while (cur <= right) { /**err：这里必须是小于等于（保证所有位置都研究过），并且注意边界是right，而不是nums.length-1（因为right右边的部分一定是2，不用再研究了）。*/
            if (nums[cur] < 1) { /*如果是0，交换到left指向位置，*/
                swap(nums, left++, cur++); /**err：注意，这种情况cur也得++，因为此时cur位置的值要麽是0要麽是1，left的位置要么是0要么是1，这两个位置的值不可能是2*/
            } else if (nums[cur] == 1) {
                cur++;
            } else { //交换后cur交换来的数还没有比较，所以cur指针不能动!!!
                swap(nums, right--, cur);
            }
        }
    }
    public void swap(int[] nums,int i,int j){
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }


    /*写法2：for循环的写法*/
    public void sortColors_for(int[] nums) {
        int p0 = 0, p2 = nums.length - 1;

        for (int i = 0; i <= p2; i++) {
            while (i <= p2 && nums[i] == 2) {
                swap2(nums, i, p2--);
            }
            if (nums[i] == 0) {
                swap2(nums, i, p0++);
            }
        }
    }

    private void swap2(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }



    /*287. 寻找重复数
    * 给定一个包含 n + 1 个整数的数组 nums ，其数字都在 [1, n] 范围内（包括 1
    * 和 n），可知至少存在一个重复的整数。
    假设 nums 只有 一个重复的整数 ，返回 这个重复的数 。
    你设计的解决方案必须 不修改 数组 nums 且只用常量级 O(1) 的额外空间。
    * */
    /**
     *【建议的解法】 建议使用写法 findDuplicate————即 slow 和 fast 的初始值为0.....原因如下：
     *      如果 slow 和 fast 的初始值为0，则后面第二次循环时使用"while循环" 或者 "do-while循环"都是
     *  可以的；
     *      但是如果 slow 和 fast 的初始值为 nums[0]，则后面第二次循环时只能使用"while循环"，使用"do-while循环"
     *  结果就错了。
     *【易错点】
     *     1. 基于上面所说的两种写法区别：第一步找相等位置使用“do-while循环”（第一步务必使用“do-while循环”）；然
     *      后使用“while循环”找入环节点（不论那种写法，第二步使用"while循环"都不错）
     *     2. 第一步的时候，fast 和 slow 初始值设置的是什么；第二步重置slow 或者 fast 指针就得是什么。。。这两次
     *      的值必须相等，因为这个操作本质上等于将某一个指针重置为头结点————即第一步时初始的位置。
     *【注意】
     *      1. 这个题要求不能修改数组！！！因此使用“快慢指针”或者“二分查找”
     *      2. 【注】这个题数组是 n+1 个数，但是数值是[1,n]，因此数值作为下标是不会越界的
     *【总结】关于数组中重复数的题目————
     *      ①136：只出现一次的数字：使用异或运算，出现两次的数异或为0.
     *      ②442：标记num应该出现的位置，因为都是正数，此时将对应的位置"|num|-1"标记为负数，说
     *  明这个位置已经有对应的数了，如果下次哪个数对应的位置是负数，说明这个数就重复了
     *      ③287：只有一个重复的数，但是不允许修改数组元素，因此使用的是“foleyd判圈”算法
     * */
    /*
      解法1：快慢指针的解法————找链表入环的节点
     *【快慢指针（Floyd 判圈法）】把数组中的每一个数看作是链表的next指针。
     */
    public int findDuplicate(int[] nums) {
        /**【难点】如何理解nums中的每一个数，是把每一个数理解为节点？还是把每一个数理解为路径？？*/
        int slow = 0,fast = 0;
        /*step1：类似于环形链表找环。区别————
        *   区别1：链表通过fast.next.next实现fast一次走两步；数组这里需要通过nums[nums[fast]]实现 fast 指针
        * 一次走两步。
        *   区别2：由于链表可以使用“while(fast!=null&&fast.next!=null)”作为while条件，因此在链表中可以使用
        * “while(){}”即while循环结构；但是数组这里没有明确的终止条件，因此只能使用“do{}while();”这种循环方式。
        *   共同点：链表中的while是slow、fast先走才判断是不是相等；数组这里do{}while()会保证循环体至少执行一次
        * 才进行判断，因此虽然使用的结构不一样，但是本质内容是一样的。————其实这种现象的本质原因是因为“slow、fast指
        * 针开始的位置是一样的”，如果不先走直接判断就错了。*/
        do{ /**err：这种写法必须使用“do-while循环”。do{}while();这样的循环方法，循环体至少会执行一次。第一次执行完才会判断while条件*/
            slow = nums[slow];
            fast = nums[nums[fast]];
        }while (slow!=fast);
        /*step2：跟链表一样，重置其中的一个指针为初始位置。然后每个指针每一步都只走一步，slow、fast相等时即为所求。。
            【备注】这里直接使用 while循环 没问题，并且这里必须使用while循环，使用do-while循环就错了！！！
        */
        slow = 0; /**注：slow、fast指针初始化是多少，这里重置的时候也需要重置为多少，是对应的*/
        while (slow!=fast){ /**注：这里也成do-while循环也是可以的*/
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }


    /* 下面的写法也是对的~~ chatgpt给出的是下面的这种形式，有什么区别？
     * 疑问？最开始slow和fast的初始值，是不是必须和阶段2中slow的重置值一样，如果不一样是不
     *      是就错了.
     *      答：对，确实是这样的。为什么？？
     * */
    public int findDuplicate_chatgpt(int[] nums) {
        // 阶段 1：快慢指针找相遇点
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // 阶段 2：找到入口点（重复数）
        slow = nums[0];
        while (slow != fast) { /**err：为什么这种写法这里必须使用while？使用"do-while"就错了。*/
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow; /**这里是不是要使用nums获取slow对应的数？？答：需要直接返回slow*/
    }


    /*解法2：二分法。但有几点需要说明
    *   1. 特殊之处：二分法分的是值域，而不是索引位置
    *   2. 思路解析：我们不是对数组下标/元素位置二分，而是对取值范围 [1, n] 二分。
                定义谓词（判断条件）：
                    P(x) := 数组中 ≤ x 的元素个数 > x
                直觉：如果 ≤ x 的数比“理论最多”还多，那重复的数一定落在 [1, x]（抽屉原理）。若 count(≤x) > x，说明多出
             来的那一次来自某个 ≤x 的重复数。所以我们是在找使得 P(x) 为真的最小的 x（lower bound）。这就是重复数。
        3.
    */
    public int findDuplicate_erfen_01(int[] nums) {
        int left = 1, right = nums.length - 1; // [1, n]
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int count = 0;              // 统计 ≤ mid 的个数
            for (int v : nums) if (v <= mid) count++;

            if (count > mid) {          // P(mid) 为真 → 重复数在 [left, mid]
                ans = mid;              // 记录当前满足的位置
                right = mid - 1;        // 缩到左半边，继续找“第一个为真”
            } else {                    // P(mid) 为假 → 在右半边
                left = mid + 1;
            }
        }
        return ans; // 最后 ans 就是最小使 P(x) 为真的 x，也就是重复值 d
    }

    public int findDuplicate_erfen_02(int[] nums) {
        int l = 1, r = nums.length - 1;     // [1, n]
        while (l < r) {
            int mid = l + (r - l) / 2;
            int cnt = 0;
            for (int v : nums) if (v <= mid) cnt++;
            if (cnt > mid) r = mid;         // P(mid) 真，答案在 [l, mid]
            else l = mid + 1;               // 假，在 [mid+1, r]
        }
        return l;                           // l==r 即为最小使 P(x) 为真的点
    }





    /*31.下一个排列
    整数数组的一个 排列  就是将其所有成员以序列或线性顺序排列。

例如，arr = [1,2,3] ，以下这些都可以视作 arr 的排列：[1,2,3]、[1,3,2]、[3,1,2]、[2,3,1] 。
整数数组的 下一个排列 是指其整数的下一个字典序更大的排列。更正式地，如果数组的所有排列根据其字典顺序从小到大排列在一个容器中，那么数组的 下一个排列 就是在这个有序容器中排在它后面的那个排列。如果不存在下一个更大的排列，那么这个数组必须重排为字典序最小的排列（即，其元素按升序排列）。

例如，arr = [1,2,3] 的下一个排列是 [1,3,2] 。
类似地，arr = [2,3,1] 的下一个排列是 [3,1,2] 。
而 arr = [3,2,1] 的下一个排列是 [1,2,3] ，因为 [3,2,1] 不存在一个字典序更大的排列。
给你一个整数数组 nums ，找出 nums 的下一个排列。

必须 原地 修改，只允许使用额外常数空间。
     */
    /**
     * 【强烈建议】使用官方解，见方法nextPermutation_offical 或者 nextPermutation_2(更符合自己的想法)
     * 【如果有下一个更大的排列，则做法分为三步】
     *      step1. 从最后一个数倒着找，找到第一次升序的位置。即数组元素满足nums[i]<nums[i+1]。【注
     * 意】这里必须找出严格小于的，等于的话不行！！
     *      step2. 从最后一个数倒着找，找第一个大于nums[i]的数。。【注意】这里一定会找到，因为
     *  由第一步可以知道最起码nums[i+1]是大于nums[i]的。
     *      step3. 倒序"从i+1位置往后的数"。。。【注意】此时i+1往后所有数一定是降序的，因为根据
     *  第一步原来就是降序的，然后第2步将一个数换成了比它小但比后面数大的nums[i]，因此此时还
     *  是严格降序的
     *      【如果没有下一个更大的排列，说明原始数组就是最大的排列，因此逆序整个数组】
     *      【见方法 nextPermutation_2。如果flag初始化为-1，只需要翻转flag+1到数组结束的数，兼顾
     *   了全局有序的情况】
     * */
    public void nextPermutation(int[] nums) {
        int i = nums.length-2;
        while (i>=0){
            /*step1：先是从后面开始找到第一个升序的位置。。【即满足nums[i]<nums[i+1】*/
            if (nums[i]<nums[i+1]){
                /*step2：再从后面开始找第一个大于nums[i]的数，并交换。【一定会找到，因为至少nums[i+1]>nums[i]】*/
                for (int j=nums.length-1;j>=i+1;j--){
                    if (nums[j]>nums[i]){
                        int tmp = nums[j];
                        nums[j]= nums[i];
                        nums[i] = tmp;
                        break;
                    }
                }
                /*step3：将从i+1索引开始的子数组倒序*/
                reverse(nums,i+1);
                break;
            }
            i--; /**err：更新变量i*/
        }
        /*step4：如果原数组是严格降序的，说明此时就是最大的序列。。要改变为最小的序列————将原数组倒序*/
        if (i==-1)
            reverse(nums,0);
    }

    public void reverse(int[] nums,int l) {
        int r = nums.length - 1;
        while (l < r) {
            int tmp = nums[r];
            nums[r--] = nums[l];
            nums[l++] = tmp;
        }
    }

    /**下一个排列的官方写法。。。官方的写法比较优雅且清晰。。
     * 注意区别nextPermutation_offical写法 和 nextPermutation_another写法：
     *      ①nextPermutation_offical方法中flag变量标记的是倒着数第一个降序位置，比如初始数组如果
     * 是"[7,4,5,6,3,2,1]"，则最后flag会为2，即指向nums[2]=5。最后倒序需要从index=3开始————即从
     * flag+1的位置开始倒序。
     *      ②nextPermutation_another方法中flag变量标记的是倒着数第一个降序位置的后一个位置，比如
     * 初始数组如果是"[7,4,5,6,3,2,1]"，则最后flag会为3，即指向nums[3]=6。最后倒序需要从index=3
     * 开始————即flag的位置
     *      因此两种写法会有区别！！*/
    public void nextPermutation_offical(int[] nums) {
        int flag = nums.length - 2;
        //step1：只要不是严格升序，就不断的向前找。最后来到第一个严格升序的位置
        while (flag >= 0 && nums[flag] >= nums[flag + 1]) { //只要不满足要求，就执行j--。。while循环结束就找到了第一个严格升序的位置
            flag--;
        }
        //step2，说明确实找到了升序的位置
        if (flag >= 0) {
            int j = nums.length - 1;
            //倒着找第一个nums[j]大于nums[i]的位置
            while (j >= 0 && nums[flag] >= nums[j]) {
                j--;
            }
            swap1(nums, flag, j);
        }
        //step3：倒序flag+1开始的子数组。。并且还包含了特殊情况：整个数组已经是最大的排列了,直接翻转整个数组
        reverse(nums, flag + 1);
    }

    public void swap1(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    /*下面的解法中flag变量标记的是————"正向看第一个升序的位置"*/
    public void nextPermutation_another(int[] nums) {
        int flag = nums.length-1;
        while(flag>0&&nums[flag-1]>=nums[flag]){
            flag--;
        }

        if (flag>0){
            int j = nums.length-1;
            while(j>flag-1&&nums[j]<=nums[flag-1]){
                j--;
            }
            int tmp = nums[flag-1];
            nums[flag-1] = nums[j];
            nums[j] = tmp;
        }
        reverse_another(nums,flag);
    }

    private void reverse_another(int[] nums, int i) {
        int left = i,right = nums.length-1;
        while(left<right){
            int tmp = nums[left];
            nums[left] = nums[right];
            nums[right] = tmp;
            left++;
            right--;
        }
    }


    /*下一个排列自己的写法*/
    /**
     * 结合官方解写法 和 自己的写法 可以发现：
     *      如果想做这样的事：“在数组中查找满足指定条件的第一个位置就终止”。做这种事有两种角度—————
     *          角度1：从满足条件的角度考虑。遍历时如果满足条件则用额外的变量来记录位置；
     *          角度2：从不满足条件的角度考虑。”while(不满足条件) 循环变量--“。。。更推荐这种写法，这种写法
     *      while结束时循环变量就来到第一个满足的位置
     */
    public void nextPermutation_myMethod(int[] nums) {
        int flag = nums.length; /**【注意】这里尽量不要取Integer.MAX_VALUE!!!*/
        /*step1：从后面开始找到第一个升序（nums[i]<nums[i+1]）的位置i，用 flag 标记 i*/
        for (int i=nums.length-2;i>=0;i--){
            if (nums[i]<nums[i+1]){
                flag = i;
                break;  /**err：找到第一个就返回*/
            }
        }
        /*如果数组整体是倒序的，即flag的值没有得到更新*/
        if (flag==nums.length){ //flag没有更新说明原来的排列就是最大的排列，需要整体逆序
            reverse1(nums,0,nums.length-1);
//            return;  //【注】如果flag初始值取得是Integer.MAX_VALUE，则这里必须加return。
        }

        /*step2：倒着找第一个大于升序位置数nums[flag]的数nums[i]，并交换；交换后把flag（不包含
            flag）之后的所有数逆序。*/
        for (int i=nums.length-1;i>=flag;i--){
            if (nums[i]>nums[flag]){
                int tmp = nums[flag];
                nums[flag] = nums[i];
                nums[i] = tmp;
                reverse1(nums,flag+1,nums.length-1);
                break;  /**err：【注意】找到第一个大于的操作，完成后直接返回*/
            }

        }
    }

    private void reverse1(int[] nums, int l, int r) {
        while(l<r){
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l++;
            r--;
        }
    }


    /*下一个排列的写法，flag初始化为-1，兼顾了整个数组翻转的情况*/
    public void nextPermutation_2(int[] nums) {
        int flag = -1;
        /*step1：从后面开始找到第一个升序（nums[i]<nums[i+1]）的位置i，用 flag 标记 i*/
        for (int i = nums.length-2; i >=0 ; i--) {
            if (nums[i]<nums[i+1]){
                flag = i;
                break;
            }
        }

        /*step2：倒着找第一个大于升序位置数nums[flag]的数nums[i]，并交换；交换后把flag（不包含
            flag）之后的所有数逆序。。。。
                如果升序的位置根本就不存在，此时flag不会更新，还是-1，不会进入到这个if.*/
        if (flag>=0){      /**【说明】这里添加一个if判断flag的值，优化代码的逻辑，即使需要直接执行最后一行也不用写一段特殊逻辑*/
            for (int i = nums.length-1;i>flag; i--) {
                if (nums[i]>nums[flag]){ /**err：这里必须“严格大于”，不能带“=”*/
                    int tmp = nums[i];
                    nums[i] = nums[flag];
                    nums[flag] = tmp;
                    break; /**这样写break就可以直接跳出for循环，并且跳出if(flag>=0)*/
                }
            }
        }
        reverse2(nums,flag+1,nums.length-1); /**【说】如果整个数组是完整的降序，则falg就是初始值-1，从flag+1开始翻转数组；如果有找到flag，则从flag的下一步开始翻转也没错*/
    }

    private void reverse2(int[] nums, int l, int r) {
        while (l<r){
            int tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l++;
            r--;
        }
    }


    /**下一个排列易忽视的点
     * */
    public void nextPermutation_note(int[] nums) {
        int flag = Integer.MAX_VALUE;
        for (int i = nums.length-2; i >=0 ; i--) {
            if (nums[i]<nums[i+1]){
                flag = i;
                break;
            }
        }
        if (flag == Integer.MAX_VALUE){
            rever(nums,0,nums.length-1);
            /*因为flag的初始值是Integer.MAX_VALUE，因此这里必须加return语句。如果不加后果就是————
            *       下面的for循环不会执行，因为"i >=flag"是不成立的；
            *       但是“rever(nums,flag+1,nums.length-1);”就有问题了，flag的初始值是“Integer.MAX_VALUE”，
            *   但是“flag+1”就变成了Integer.MIN_VALUE，因此导致索引变成了负数。
            *       综上，如果flag初始值是Integer.MAX_VALUE，这里就必须加return；如果初始值是nums.length，这
            *   里不用加return就可以。*/
            return;
        }

        for (int i = nums.length-1; i >=flag ; i--) {
            if (nums[i]>nums[flag]){
                int tmp = nums[i];
                nums[i] = nums[flag];
                nums[flag] = tmp;
                break;
            }
        }
        rever(nums,flag+1,nums.length-1);
    }

    private void rever(int[] nums, int l, int r) {
        while (l<r){
            int tmp  =nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            r--;
            l++;
        }
    }



    public static void main(String[] args) {
//        int[] arr = {0,0,0,2,0,2,2,0};
//        new _16tricks().sortColors(arr);
//        System.out.println(Arrays.toString(arr));
//
//        int[] par = {1, 2, 3, 2};
//        int duplicate = new _16tricks().findDuplicate(par);
//        System.out.println(duplicate);


        int[] a = new int[]{3,2,1};
//        new _16tricks().nextPermutation(a);
    }
}

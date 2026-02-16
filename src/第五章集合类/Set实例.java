package 第五章集合类;

import java.util.HashSet;
import java.util.Set;

/**
 * 🎴 场景三：扑克牌 —— Set (去重，无序)
 * 
 * 生活类比：就像一副扑克牌。牌堆里不能有两张完全一样的牌。
 * 
 * 核心特点：
 * 1. 无序：存进去和拿出来顺序可能不一样
 * 2. 不可重复：自动去重
 */
public class Set实例 {
    public static void main(String[] args) {
        // 1. 创建一个牌堆 (Set)
        Set<Integer> poker = new HashSet<>();

        // 2. 往牌堆里发牌 (add)
        poker.add(1);
        poker.add(2);
        poker.add(3);
        poker.add(2); // 重复了！这次 add 会失败，Set 会自动去重
        poker.add(4);

        // 3. 查看牌堆
        System.out.println("我的手牌：" + poker); 

        // 4. 判断有没有某张牌 (contains)
        if (poker.contains(3)) {
            System.out.println("我有 3 这张牌！");
        }

        // 5. 遍历手牌
        System.out.println("---- 遍历手牌 ----");
        for (Integer card : poker) {
            System.out.println("牌面：" + card);
        }
    }
}
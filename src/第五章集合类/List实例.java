package 第五章集合类;

import java.util.ArrayList;
import java.util.List;

/**
 * 📋 场景一：排队买东西 —— List (有序，可重复)
 * 
 * 生活类比：就像排队买票，队伍里的每个人都有一个位置（索引）。你可以通过位置号找到人。
 * 
 * 核心特点：
 * 1. 有序：怎么放进去，怎么拿出来
 * 2. 可重复：可以存两个一样的元素
 * 3. 有索引：可以通过索引（位置）操作元素
 */
public class List实例 {
    public static void main(String[] args) {
        // 1. 创建一个队伍 (List)
        List<String> queue = new ArrayList<>();

        // 2. 往队伍里加人 (add)
        queue.add("张三");
        queue.add("李四");
        queue.add("王五");
        queue.add("张三"); // List 允许重复

        System.out.println("排队情况：" + queue); 

        // 3. 插队！ (指定索引添加)
        queue.add(1, "插队的赵六");
        System.out.println("插队后：" + queue); 

        // 4. 通过位置找人 (get)
        String person = queue.get(0); // 第一个位置是 0
        System.out.println("排在第一个的是：" + person); 

        // 5. 因为有顺序，所以可以用普通 for 循环遍历
        System.out.println("---- 遍历队伍 ----");
        for (int i = 0; i < queue.size(); i++) {
            System.out.println("位置 " + i + " 的人是：" + queue.get(i));
        }
    }
}
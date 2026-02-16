package 第五章集合类;

import java.util.HashMap;
import java.util.Map;

/**
 * 🛒 场景二：购物车 —— Map (键值对)
 * 
 * 生活类比：就像储物柜。你存东西的时候给一个钥匙号 (Key)，取东西的时候必须用钥匙号才能拿到东西 (Value)。
 * 
 * 核心特点：
 * 1. 键值对：Key-Value 形式存储
 * 2. 键不能重复：钥匙号不能一样（如果重复，新值覆盖旧值）
 * 3. 值可以重复：东西可以一样
 */
public class Map实例 {
    public static void main(String[] args) {
        // 1. 创建一个购物车 (Map)
        Map<String, Double> cart = new HashMap<>();

        // 2. 往购物车里加商品 (put)
        cart.put("苹果", 5.5);
        cart.put("香蕉", 3.0);
        cart.put("笔记本", 500.0);

        // 3. 查看购物车
        System.out.println("购物车：" + cart); 

        // 4. 根据商品名查价格 (get)
        Double price = cart.get("苹果");
        System.out.println("苹果的价格是：" + price); 

        // 5. 如果不小心 put 了重复的 Key，后面的会把前面的覆盖掉
        cart.put("苹果", 6.0); // 苹果涨价了
        System.out.println("涨价后苹果的价格：" + cart.get("苹果")); 

        // 6. 遍历购物车
        System.out.println("---- 详细清单 ----");
        for (Map.Entry<String, Double> entry : cart.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
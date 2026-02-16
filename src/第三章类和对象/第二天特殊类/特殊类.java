package 第三章类和对象.第二天特殊类;

/**
 * 特殊类演示：主要介绍包装类（Wrapper Classes）和 String 类的特性
 * 重点：装箱/拆箱、不可变性、字符串常量池
 */
public class 特殊类 {

    public static void main(String[] args) {
        // 1. 包装类 (Wrapper Classes)
        // Java为8种基本数据类型提供了对应的引用类型
        demonstrateWrapperClasses();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // 2. String 类的特性
        // String 是不可变类 (Immutable)
        demonstrateStringImmutability();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // 3. 字符串常量池演示
        demonstrateStringPool();
    }

    /**
     * 演示包装类的使用：装箱、拆箱、自动转换
     */
    private static void demonstrateWrapperClasses() {
        System.out.println("1. 包装类演示 (Wrapper Classes):");

        // 手动装箱：基本类型 -> 包装类型
        Integer intObj = new Integer(100); // 已过时，推荐 valueOf
        Integer intObj2 = Integer.valueOf(100);

        // 自动装箱 (Autoboxing)
        Integer autoBoxed = 200;
        System.out.println("自动装箱：int -> Integer: " + autoBoxed);

        // 手动拆箱：包装类型 -> 基本类型
        int primitive = intObj.intValue();

        // 自动拆箱 (Unboxing)
        int autoUnboxed = autoBoxed;
        System.out.println("自动拆箱：Integer -> int: " + autoUnboxed);

        // 包装类的常用常量
        System.out.println("Integer 最大值: " + Integer.MAX_VALUE);
        System.out.println("Double NaN: " + Double.NaN);

        // 类型转换
        String strNum = "123";
        int parsedInt = Integer.parseInt(strNum);
        System.out.println("字符串转整数: " + parsedInt);
    }

    /**
     * 演示 String 的不可变性 (Immutability)
     */
    private static void demonstrateStringImmutability() {
        System.out.println("2. String 不可变性演示:");

        String str = "Hello";
        System.out.println("原始字符串: " + str + " (地址: " + System.identityHashCode(str) + ")");

        // 尝试修改字符串
        String modifiedStr = str.concat(" World");

        // 原始字符串并未改变，而是创建了新对象
        System.out.println("原字符串未变: " + str + " (地址: " + System.identityHashCode(str) + ")");
        System.out.println("新字符串: " + modifiedStr + " (地址: " + System.identityHashCode(modifiedStr) + ")");

        // 其他不可变操作
        String upper = str.toUpperCase();
        System.out.println("toUpperCase() 返回新对象: " + upper);
        System.out.println("原对象依然不变: " + str);
    }

    /**
     * 演示字符串常量池和内存分配
     */
    private static void demonstrateStringPool() {
        System.out.println("3. 字符串常量池演示:");

        // 字面量创建：放入常量池
        String s1 = "Java";
        String s2 = "Java";

        // 直接赋值会从常量池获取，指向同一内存地址
        System.out.println("s1 == s2: " + (s1 == s2)); // true (地址相同)
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // true (内容相同)

        // 使用 new 创建：强制在堆中创建新对象
        String s3 = new String("Java");
        String s4 = new String("Java");

        // new 创建的对象地址不同，但内容相同
        System.out.println("s3 == s4: " + (s3 == s4)); // false (地址不同)
        System.out.println("s3.equals(s4): " + s3.equals(s4)); // true (内容相同)

        // intern() 方法演示
        String s5 = s3.intern(); // 尝试放入常量池
        String s6 = "Java";
        System.out.println("s5 == s6: " + (s5 == s6)); // true (现在指向常量池同一对象)
    }
}
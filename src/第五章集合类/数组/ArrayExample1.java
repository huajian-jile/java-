package 第五章集合类.数组;
/*
* 📝 实例 1：给数组起个总名字（声明与赋值）
*
* */
public class ArrayExample1 {
    public static void main(String[] args) {
        // 方式一：先声明，再赋值
        // 意思是：申请 5 个连续的房间，专门用来住 int 类型的数字
        int[] numbers = new int[5];

        // 给每个房间放东西（索引从 0 开始）
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        // 方式二：一步到位，直接初始化（更常用）
        // 不用写个数，Java 自己数
        String[] names = {"张三", "李四", "王五"};

        System.out.println("第一个数字是：" + numbers[0]); // 输出 10
        System.out.println("第三个名字是：" + names[2]);  // 输出 王五
    }
}
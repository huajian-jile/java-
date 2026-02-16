package 第四章异常处理;

public class Throw示例 {
    
    // 定义一个检查年龄的方法
    public static void checkAge(int age) {
        if (age < 0) {
            // 手动抛出一个异常
            // 意思是：“我不干了！这不符合规矩！”
            throw new IllegalArgumentException("年龄不能是负数：" + age);
        } else {
            System.out.println("年龄合法：" + age);
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(-5); // 传一个非法的年龄
        } catch (IllegalArgumentException e) {
            System.out.println("捕获到非法参数：" + e.getMessage());
        }
    }
}
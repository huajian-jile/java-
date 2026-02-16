package 第四章异常处理;

public class 异常入门 {
    public static void main(String[] args) {
        System.out.println("程序开始");

        // 1. 模拟一个肯定会出错的操作：除以0
        // 如果不加处理，程序在这里就会崩溃，后面的代码都不执行了
        try {
            System.out.println("尝试做除法：10 / 0");
            int result = 10 / 0; // 这里会抛出 ArithmeticException (算术异常)
            System.out.println("结果是：" + result); // 这行代码永远不会执行
            
        } catch (Exception e) {
            // 只要上面 try 里出了错，程序会立刻跳到这里来
            System.out.println("哎呀，出错了！不能除以0哦。");
            // e.printStackTrace(); // 这是给程序员看的详细报告，初学者先不用管
        }

        System.out.println("程序继续运行，没有崩溃！"); 
        // 看，如果不加 try-catch，这行代码打印不出来
    }
}
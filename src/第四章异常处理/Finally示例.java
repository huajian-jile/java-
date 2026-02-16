package 第四章异常处理;

public class Finally示例 {
    public static void main(String[] args) {
        try {
            System.out.println("1. 打开保险柜（模拟资源占用）");
            System.out.println("2. 拿钱...");
            int money = 100 / 0; // 哎呀，出意外了！
            
        } catch (Exception e) {
            System.out.println("3. 抓住异常：发生意外了！");
            
        } finally {
            // 即使上面出了天大的事，这里的代码一定会执行
            System.out.println("4. 必须执行：不管拿没拿到钱，都要把保险柜关上！");
            // 在真实开发中，这里通常用来关闭文件、关闭数据库连接，防止内存泄漏
        }
        System.out.println("5. 程序结束");
    }
}
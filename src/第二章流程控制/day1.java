package 第二章流程控制;

import java.util.Scanner;

 class day1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 定义商品常量 (把数字定义为有意义的名字)
        final int COKE = 1;
        final int WATER = 2;
        final int CHIPS = 3;
        final int EXIT = 0; // 定义退出指令

        // 商品库存 (变量，买了会减少)//这里有点超出了，但是没关系，可以不看。
        int[] stocks = {0, 3, 2, 1}; // 索引0不用，索引1对应可乐库存...
        final double[] prices = {0, 3.0, 2.0, 5.5}; // 价格数组
        String[] names = {"", "可乐", "水", "薯片"};
        //知道这里，都是能看懂就看，看不懂就过，先入门，再回头。
        System.out.println("🚀 欢迎使用24小时自动贩卖机！");

        // ==========================================
        // 核心逻辑：外层大循环 (只要不输入0，就一直运行)
        // ==========================================
        while (true) { // 这是一个死循环，除非内部遇到 break，否则永不结束
            System.out.println("\n--- 当前库存 ---");
            System.out.println("【1】" + names[1] + " ¥" + prices[1] + " (剩" + stocks[1] + ")");
            System.out.println("【2】" + names[2] + " ¥" + prices[2] + " (剩" + stocks[2] + ")");
            System.out.println("【3】" + names[3] + " ¥" + prices[3] + " (剩" + stocks[3] + ")");
            System.out.println("【0】退出系统 (结算并离开)");
            System.out.println("----------------");

            System.out.print("请选择商品编号: ");
            int choice = scanner.nextInt();//获取你键盘输入的按钮

            // ==========================================
            // 1. 第一层判断：是否要退出？
            // ==========================================
            if (choice == EXIT) {
                System.out.println("👋 感谢光临，再见！");
                break; // 跳出循环，结束程序
            }

            // ==========================================
            // 2. 第二层判断：商品是否存在且有库存？
            // ==========================================
            if (choice < 1 || choice > 3) {
                System.out.println("❌ 错误：没有这个商品！");
                continue; // 结束本次循环，重新回到开头问用户
            }

            if (stocks[choice] <= 0) {
                System.out.println("❌ 抱歉，" + names[choice] + "已售罄！");
                continue; // 跳过购买流程，去问下一次买什么
            }

            // ==========================================
            // 3. 执行购买流程
            // ==========================================
            System.out.println("您选择了：" + names[choice] + "，价格: ¥" + prices[choice]);

            // 模拟投币逻辑（简化版，不循环投币了，直接输入总金额）
            System.out.print("请投币 (输入金额): ");
            double money = scanner.nextDouble();

            if (money >= prices[choice]) {
                // 库存减一
                stocks[choice]--;

                double change = money - prices[choice];
                System.out.println("✅ 购买成功！请取走【" + names[choice] + "】");
                if (change > 0) {
                    System.out.println("找回零钱: ¥" + change);
                }
            } else {
                System.out.println("❌ 金额不足，购买失败。");
            }

            // 无论买没买成功，都继续回到循环开头，问下一次买什么
            System.out.println("--- 等待您的下一次选择 ---\n");
        }

        // 关闭资源
        scanner.close();
    }
}
package 第一章数据结构变量常量运算符;

 class day1 {
    public static void main(String[] args) {

    //第一章：变量常量，运算符，数据结构
        System.out.println("         超市购物小票");
        System.out.println("=============================");

        // ==========================================
        // 1. 【变量和常量】定义
        // ==========================================
        // 商品信息
        String appleName = "红富士苹果";          // String: 字符串
        String milkName = "纯牛奶";              // String: 字符串

        // 价格 (常量：用 final 修饰)
        final double PRICE_APPLE = 5.5;          // double: 苹果单价
        final double PRICE_MILK = 6.0;           // double: 牛奶单价

        // 购物车数据
        int weightApple = 3;                     // int: 买了3斤苹果
        int countMilk = 2;                       // int: 买了2盒牛奶

        double userBalance = 50.0;               // double: 用户钱包余额
        int textprice=100;
        textprice=0;

        System.out.println("做个有意思的实验：看看变量textprice等于100，还是0");
        System.out.println(textprice);
        System.out.println("再尝试一下final int textprice=100; textprice=0会怎么样");
        // ==========================================
        // 2. 【运算符】计算逻辑
        // ==========================================
        // 计算商品小计
        double totalApple = weightApple * PRICE_APPLE;
        double totalMilk = countMilk * PRICE_MILK;

        // 计算订单总金额
        double orderTotal = totalApple + totalMilk;

        // ==========================================
        // 3. 【逻辑判断】
        // ==========================================
        // 判断是否满足免运费条件 (满39元包邮)
        final double FREE_SHIPPING_LIMIT = 39;
        boolean isFreeShipping = orderTotal >= FREE_SHIPPING_LIMIT;

        // 判断余额是否充足
        boolean canPay = userBalance >= orderTotal;

        // ==========================================
        // 4. 【输出】打印账单
        // ==========================================

        // 打印商品明细
        System.out.println(appleName + " x" + weightApple + "斤 @ ¥" + PRICE_APPLE + "/斤 : ¥" + totalApple);
        System.out.println(milkName + " x" + countMilk + "盒 @ ¥" + PRICE_MILK + "/盒 : ¥" + totalMilk);
        System.out.println("-".repeat(30));
        System.out.println("【总计】: ¥" + orderTotal);
        //下一章节预习
        // 打印运费状态 (三元运算符)
        String shippingStatus = isFreeShipping ? "✅ 已包邮" : "🚚 需要运费";
        System.out.println("【状态】: " + shippingStatus);


        // 最终支付判断
        if (canPay) {
            double remainingBalance = userBalance - orderTotal;
            System.out.println("【支付】: 支付成功！剩余余额: ¥" + remainingBalance);
        } else {
            System.out.println("【支付】: ❌ 余额不足，请充值！");
        }

        System.out.println("=".repeat(30));
    }


}
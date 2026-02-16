package 第三章类和对象.第四天接口和抽象类.贴近业务的实战实例;

// 抽象类：支付模板
// 定义了支付的骨架流程，子类不能改流程，只能改具体怎么付钱
abstract class Payment {
    
    // 模板方法：定义了支付的固定流程
    public final void executePayment(double amount) {
        System.out.println("开始支付流程...");
        validate();           // 1. 验证
        processPayment(amount); // 2. 扣款 (抽象的，子类实现)
        logTransaction(amount); // 3. 记录日志
        System.out.println("支付流程结束。\n");
    }

    // 具体方法：所有支付都需要验证参数
    private void validate() {
        System.out.println("验证支付参数...");
    }

    // 具体方法：所有支付都需要记录日志
    private void logTransaction(double amount) {
        System.out.println("记录日志：成功支付 " + amount + " 元");
    }

    // 抽象方法：具体怎么扣钱，由子类决定
    protected abstract void processPayment(double amount);
}

// 微信支付
class WeChatPayment extends Payment {
    @Override
    protected void processPayment(double amount) {
        System.out.println("正在使用微信支付 " + amount + " 元");
    }
}

// 支付宝支付
class AliPayPayment extends Payment {
    @Override
    protected void processPayment(double amount) {
        System.out.println("正在使用支付宝支付 " + amount + " 元");
    }
}
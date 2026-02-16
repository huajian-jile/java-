package 第三章类和对象.第四天接口和抽象类.贴近业务的实战实例;

public class BusinessMain {
    public static void main(String[] args) {
        // --- 测试抽象类 (业务模板) ---
        Payment wxPay = new WeChatPayment();
        Payment aliPay = new AliPayPayment();
        
        // 虽然具体实现不同，但执行的流程是一样的
        wxPay.executePayment(100.0);
        aliPay.executePayment(50.0);

        // --- 测试接口 (能力契约) ---
        Order order = new Order("ORD001", 99.9);
        System.out.println("订单JSON: " + order.toJson());
    }
}
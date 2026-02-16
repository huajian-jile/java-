package 第三章类和对象.第四天接口和抽象类.贴近业务的实战实例;

// 接口：可转JSON
interface Jsonable {
    String toJson();
}

// 订单类实现了 Jsonable 接口
class Order implements Jsonable {
    private String orderId;
    private double price;

    public Order(String orderId, double price) {
        this.orderId = orderId;
        this.price = price;
    }

    @Override
    public String toJson() {
        return "{\"orderId\":\"" + orderId + "\", \"price\":" + price + "}";
    }
}
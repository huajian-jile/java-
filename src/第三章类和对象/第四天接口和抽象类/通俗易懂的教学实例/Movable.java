package 第三章类和对象.第四天接口和抽象类.通俗易懂的教学实例;

// 接口：可移动
// 它定义了“能做什么”——具备移动的能力
interface Movable {
    // 接口中的方法默认是 public abstract 的
    void move();

    // Java 8+ 默认方法（带实现）
    default void stop() {
        System.out.println("停止移动");
    }
}

// 机器人类：它“能”移动
// 机器人不是动物，但它有移动的能力
class Robot implements Movable {
    private String name;

    public Robot(String name) {
        this.name = name;
    }

    @Override
    public void move() {
        System.out.println(name + " 机器人正在行走");
    }
}

// 汽车类：它“能”移动
class Car implements Movable {
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    @Override
    public void move() {
        System.out.println(brand + " 汽车正在飞驰");
    }
}
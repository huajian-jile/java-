package 第三章类和对象.第四天接口和抽象类.通俗易懂的教学实例;

public class Main {
    public static void main(String[] args) {
        // --- 测试抽象类 ---
        Animal dog = new Dog("旺财");
        Animal cat = new Cat("咪咪");
        
        dog.eat();        // 通用功能
        dog.makeSound();  // 特定实现
        
        cat.eat();
        cat.makeSound();

        System.out.println("--- 分割线 ---");

        // --- 测试接口 ---
        Movable robot = new Robot("小铁");
        Movable car = new Car("特斯拉");
        
        robot.move(); // 不同类的对象，执行同样的动作
        car.move();
        
        // 调用默认方法
        robot.stop();
    }
}
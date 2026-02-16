package 第三章类和对象.第三天封装继承多态;
/**
 * 封装、继承、多态是面向对象编程（OOP）的三大核心特性。
 * 本类通过一个简单的动物示例来演示这三个概念的综合应用。
 */
public class 封装继承多态 {

    // 主方法，程序入口
    public static void main(String[] args) {
        // 创建 Dog 和 Cat 对象
        Animal myDog = new Dog("旺财", 3);
        Animal myCat = new Cat("咪咪", 2);

        // 调用方法，展示多态性
        myDog.makeSound(); // 输出：旺财 在汪汪叫
        myCat.makeSound(); // 输出：咪咪 在喵喵叫

        // 展示封装：通过公共方法访问私有属性
        System.out.println("狗狗信息：" + myDog.getName() + "，年龄：" + myDog.getAge());
        System.out.println("猫咪信息：" + myCat.getName() + "，年龄：" + myCat.getAge());
    }
}

// 父类 Animal
class Animal {
    // 封装：属性私有化
    private String name;
    private int age;

    // 构造方法
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter 和 Setter 方法（封装的一部分）
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // 通用方法，子类可重写（实现多态）
    public void makeSound() {
        System.out.println(name + " 发出声音");
    }
}

// 子类 Dog，继承 Animal
class Dog extends Animal {
    // 构造方法
    public Dog(String name, int age) {
        super(name, age);
    }

    // 重写父类方法，实现多态
    @Override
    public void makeSound() {
        System.out.println(getName() + " 在汪汪叫");
    }
}

// 子类 Cat，继承 Animal
class Cat extends Animal {
    // 构造方法
    public Cat(String name, int age) {
        super(name, age);
    }

    // 重写父类方法，实现多态
    @Override
    public void makeSound() {
        System.out.println(getName() + " 在喵喵叫");
    }
}
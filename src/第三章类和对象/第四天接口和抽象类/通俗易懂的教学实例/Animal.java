package 第三章类和对象.第四天接口和抽象类.通俗易懂的教学实例;

// 抽象类：动物
// 它定义了“是什么”——是一种生物，会吃东西，会叫。
abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    // 1. 具体方法：所有动物都会吃东西，行为基本一致
    public void eat() {
        System.out.println(name + " 正在吃东西...");
    }

    // 2. 抽象方法：所有动物都会叫，但叫声各不相同，子类必须去实现
    public abstract void makeSound();
}

// 狗类：继承动物
// 狗“是”一种动物
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " 汪汪汪！");
    }
}

// 猫类：继承动物
// 猫“是”一种动物
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " 喵喵喵！");
    }
}
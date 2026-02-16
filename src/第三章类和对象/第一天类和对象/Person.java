package 第三章类和对象.第一天类和对象;

 class Person {
    // 1. 属性 (成员变量) -
    // 描述这个类长什么样（比如：人类有身高、体重）
    int height;
    float weight;
    char sex;
    boolean is_rich, handsome;

    // 2. 方法 (成员函数) -
    // 描述这个类能干什么（比如：人类会说话、会走路）
    void eat(){
        System.out.println("吃饭");
    }
    int paobu(){
        int bushu=10000;//跑了一万步
        System.out.println("跑步");
        System.out.println(bushu);
        return bushu;
    }
    //后面加的
    
    void tanlianai(){
        System.out.println("我去谈恋爱了兄弟们");
     }
    //3.初始化方法，(构造函数)-
    //光有人这个类是不行的，还要有人怎么来的。你刚来到这个世界的出场设置
    //这个方法还是可以选择的，比如带不同的参数进去，Person(int a,int b,int c)
    //也可以不带，就相当于你还是一个......
    public Person(){
        this.height=185;
        this.weight= 130.5F;
        this.sex ='男';
        this.is_rich=true;
        this.handsome=true;
    }
    public Person(int height,float weight,char sex,boolean is_rich,boolean handsome){
        this.height=height;
        this.weight=weight;
        this.sex =sex;
        this.is_rich=is_rich;
        this.handsome=handsome;
    }
    @Override
    public String toString() {
        return "Person{" +
                "height=" + height +
                ", weight=" + weight +
                ", sex=" + sex +
                ", is_rich=" + is_rich +
                ", handsome=" + handsome +
                '}';
    }
    public static void main(String[] args) {
        //现在创建一个具体的对象，也就是你刚出生的样子，他会默认调用初始化的方法哦。
        Person 小帅 = new Person();
        System.out.println(小帅);
        //比如现在就在调用
        //    public Person(){
        //        this.height=185;
        //        this.weight= 130.5F;
        //        this.sex ='男';
        //        this.is_rich=true;
        //        this.handsome=true;
        //    }


       //不闹了，我先把我自己创建出来，现在初始化调用的是这个了
        //    public Person(int height,float weight,char sex,boolean is_rich,boolean handsome){
        //        this.height=height;
        //        this.weight=weight;
        //        this.sex =sex;
        //        this.is_rich=is_rich;
        //        this.handsome=handsome;
        //    }
        Person 我自己 = new Person(185, 115.0F,'男',false,true);
        System.out.println(我自己);
        //我要行动了。也就是调用方法
        我自己.eat();
        我自己.paobu();
        //现在我感觉我太无聊了，我要去谈恋爱去，怎么做呢？
        //做不了，因为人类的模板里，没有谈恋爱的方法，所以去改一下人类的模板，去加一个谈恋爱的方法。
        //void tanlianai(){
        // System.out.println("我去谈恋爱了兄弟们");
        // }
        //把这个方法加入到人类的模板里，哥们就可以谈恋爱了。
        我自己.tanlianai();
    }

}

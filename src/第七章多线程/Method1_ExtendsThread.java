package 第七章多线程;

class MyThread extends Thread {
    // 重写 run 方法，写你要干的活
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("方式一: " + Thread.currentThread().getName() + " 打印: " + i);
            try {
                Thread.sleep(500); // 睡眠 0.5秒
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Method1_ExtendsThread {
    public static void main(String[] args) {
        // 创建两个线程对象
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        
        // 启动线程 (必须用 start，不能用 run)
        t1.start();
        t2.start();
    }
}
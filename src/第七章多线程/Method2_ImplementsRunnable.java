package 第七章多线程;

class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("方式二: " + Thread.currentThread().getName() + " 打印: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Method2_ImplementsRunnable {
    public static void main(String[] args) {
        // 1. 创建任务
        MyRunnable task = new MyRunnable();
        
        // 2. 把任务交给线程处理
        Thread t1 = new Thread(task, "线程-A");
        Thread t2 = new Thread(task, "线程-B");
        
        // 3. 启动
        t1.start();
        t2.start();
    }
}
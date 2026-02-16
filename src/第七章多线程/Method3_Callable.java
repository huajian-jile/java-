package 第七章多线程;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

class MyCallable implements Callable<String> {
    private int id;

    public MyCallable(int id) {
        this.id = id;
    }

    @Override
    public String call() throws Exception {
        // 模拟耗时计算
        Thread.sleep(1000);
        return "任务 " + id + " 执行完毕，结果为 100";
    }
}

public class Method3_Callable {
    public static void main(String[] args) throws Exception {
        // 1. 创建任务
        MyCallable task1 = new MyCallable(1);
        MyCallable task2 = new MyCallable(2);

        // 2. 包装任务 (FutureTask 实现了 Runnable)
        FutureTask<String> futureTask1 = new FutureTask<>(task1);
        FutureTask<String> futureTask2 = new FutureTask<>(task2);

        // 3. 交给线程执行
        new Thread(futureTask1).start();
        new Thread(futureTask2).start();

        // 4. 获取结果 (这一步会阻塞，直到结果算出来)
        // 如果还没算完，main线程会在这里等待
        System.out.println(futureTask1.get()); 
        System.out.println(futureTask2.get());
    }
}
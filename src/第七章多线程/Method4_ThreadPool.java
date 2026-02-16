package 第七章多线程;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class PoolTask implements Runnable {
    private int taskId;

    public PoolTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("线程池分配的线程: " + Thread.currentThread().getName() 
                         + " 正在执行任务: " + taskId);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Method4_ThreadPool {
    public static void main(String[] args) {
        // 创建一个固定大小为 3 的线程池
        ExecutorService pool = Executors.newFixedThreadPool(3);

        // 提交 5 个任务
        // 池子里只有 3 个线程，所以会复用这 3 个线程来执行 5 个任务
        for (int i = 0; i < 5; i++) {
            pool.submit(new PoolTask(i));
        }

        // 关闭线程池 (不再接收新任务，但会等待已提交的任务执行完毕)
        pool.shutdown();
    }
}
import com.concurrency.executor.MultiThreadingWithExecutorService;
import com.concurrency.sequence.Sequence;
import com.concurrency.thread.MultiThreadingWithThreads;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello world!");
        Sequence sequence = new Sequence();
        sequence.calculateTime();
        System.out.println();
        MultiThreadingWithExecutorService multiThreadingWithExecutorService = new MultiThreadingWithExecutorService();
        multiThreadingWithExecutorService.calculateTime();
        System.out.println();
        MultiThreadingWithThreads multiThreadingWithThreads = new MultiThreadingWithThreads();
        multiThreadingWithThreads.calculateTime();
    }
}
import java.util.Random;
import java.util.concurrent.*;

public class 并发操作 {

    public static class AService {
        static int get() {
            Random random = new Random();
            int i = random.nextInt(100);
            System.out.println("A:" + i);
            return i;
        }
    }

    public static class BService {
        static int get() {
            Random random = new Random();
            int i = random.nextInt(100);
            System.out.println("A:" + i);
            return i;
        }
    }

    public static class CService {
        static int get() {
            Random random = new Random();
            int i = random.nextInt(100);
            System.out.println("A:" + i);
            return i;
        }
    }

    static volatile int result;

    /**
     * 并发获取数据并相加
     */
    public static void concurrentGetAndAddNumber() throws ExecutionException, InterruptedException {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(6, 12, 5,
                TimeUnit.SECONDS, new LinkedBlockingDeque<>(16), Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());

        CompletableFuture<Integer> integerCompletableFutureA = CompletableFuture.supplyAsync(AService::get, threadPoolExecutor);

        CompletableFuture<Integer> integerCompletableFutureB = CompletableFuture.supplyAsync(BService::get, threadPoolExecutor);

        CompletableFuture<Integer> integerCompletableFutureC = CompletableFuture.supplyAsync(CService::get, threadPoolExecutor);

        CompletableFuture.allOf(integerCompletableFutureA, integerCompletableFutureB, integerCompletableFutureC).get();

        CompletableFuture<Integer> integerCompletableFutureA1 = integerCompletableFutureA.whenCompleteAsync((res, thr) -> {
            add(res);
        }, threadPoolExecutor);

        CompletableFuture<Integer> integerCompletableFutureB1 = integerCompletableFutureB.whenCompleteAsync((res, thr) -> {
            add(res);
        }, threadPoolExecutor);

        CompletableFuture<Integer> integerCompletableFutureC1 = integerCompletableFutureC.whenCompleteAsync((res, thr) -> {
            add(res);
        }, threadPoolExecutor);

        CompletableFuture.allOf(integerCompletableFutureA1, integerCompletableFutureB1, integerCompletableFutureC1).get();

        threadPoolExecutor.shutdown();
    }

    public synchronized static void add(int other) {
        result += other;
    }

    public static void main(String[] args) {
        try {
            concurrentGetAndAddNumber();
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("结果:" + result);
    }

}

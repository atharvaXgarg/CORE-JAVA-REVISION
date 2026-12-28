package Executor_service.MultiThread;

import java.util.concurrent.*;

public class TestingFutures {
    static void main() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        FetchName abc=new FetchName("abc");
        FetchName xyz=new FetchName("xyz");
        FetchName abcd=new FetchName("abcd");
        Future <String> name1=executorService.submit(abc);
        Future <String> name2=executorService.submit(xyz);
        Future <String> name3=executorService.submit(abcd);
        System.out.println("full name is "+name1.get());
        System.out.println("full name is "+name2.get());
        System.out.println("full name is "+name3.get());
        executorService.shutdown();


    }
}

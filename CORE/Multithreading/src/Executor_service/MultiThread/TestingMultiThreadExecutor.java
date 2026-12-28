package Executor_service.MultiThread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestingMultiThreadExecutor {
    static void main() throws InterruptedException {
        ExecutorService service= Executors.newFixedThreadPool(3);
        printTask p1=new printTask('#');
        printTask p2=new printTask('*');
        printTask p3=new printTask('&');
        service.submit(p1);
        service.submit(p2);
        service.submit(p3);
        service.shutdown();
        if(!service.awaitTermination(100, TimeUnit.MILLISECONDS)){
            System.out.println("\nService termination failed");
            service.shutdownNow();
        }
    }
}
class printTask implements Runnable{
    long startTime=System.currentTimeMillis();

    private char ch;
    public printTask(char ch){
        this.ch=ch;
    }
    @Override
    public void run() {
        for (int i=0;i<1000;i++){
            System.out.printf("%c%d ",ch,i);
        }long endTime=System.currentTimeMillis();
        System.out.printf("\n%c %s is completed in %d ms\n",ch,Thread.currentThread().getName(),(endTime-startTime));
    }
}

package Executor_service.singleThread;



import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestingSingleThreadExecutor {
    static void main() {
        ExecutorService service=Executors.newSingleThreadExecutor();
        printTask task1=new printTask('*');
        service.submit(task1);
        service.shutdown();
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


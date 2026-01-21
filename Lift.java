import java.util.HashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Lift {
    public static  void main(String[] args) throws InterruptedException, ExecutionException {
        HashSet<Integer> hash=new HashSet<>();
        AtomicInteger current_lift = new AtomicInteger(1);
        System.out.println(current_lift);
        ExecutorService service = Executors.newFixedThreadPool(1);
        /*Thread t1 = new Thread(
                () -> Service.get_request(hash));
        t1.start();
        t1.join();*/
        while(true) {
            Thread t1 = new Thread(
                    () -> Service.get_request(hash));
            t1.start();
            t1.join();
            Future<Integer> f1 = service.submit(() -> {
                return Service.nearer_distance(current_lift.get(), hash);
            });
            current_lift.set(f1.get());
            hash.remove(f1.get());
            System.out.println("lift at"+f1.get());
                if(Service.ishashEmpty(hash)){
                    break;
                }
        }
        System.out.println("all request completed");
    }
}

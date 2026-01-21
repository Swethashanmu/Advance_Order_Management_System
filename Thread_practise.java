import java.util.PriorityQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class Thread_practise {
    static PriorityQueue<Model> gobal=new PriorityQueue<>();
    static ExecutorService thread=Executors.newFixedThreadPool(2);
    public static void run_task(){
        thread.execute(()->gobal.add(new Model(Model.priority.HIGH)));
        thread.execute(()->gobal.add(new Model(Model.priority.LOW)));
        thread.execute(()->gobal.add(new Model(Model.priority.HIGH)));
        thread.execute(()->gobal.add(new Model(Model.priority.MEDIUM)));
    }
    public static void main(String[] args){
        run_task();
        while(!gobal.isEmpty()){
            System.out.println(gobal.poll());
        }
   }
}

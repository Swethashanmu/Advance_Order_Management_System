package utillity;
import Model.Product;
import servlet.Gobalservlet;
import java.sql.SQLException;
import java.util.*;
public class Multi_Warehouse {
    public static Object monitor = new Object();
    public static volatile boolean flag=false;
    public void updat_product() {
        Warehouse1 house1 = new Warehouse1(copyList(Gobalservlet.list));
        Warehouse1 house2 = new Warehouse1(copyList(Gobalservlet.list));
        Warehouse1 house3 = new Warehouse1(copyList(Gobalservlet.list));
        Thread t1 = new Thread(house1, "w1");
        Thread t2 = new Thread(house2, "w2");
        Thread t3 = new Thread(house3, "w3");
        Thread t4 = new Thread(new Aggricate(house1, house2, house3));
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
    public static List<Product> copyList(HashMap<Integer,Product> original) {
        List<Product> newList=new ArrayList<>();
        Collection<Product> collect = original.values();
        newList.addAll(collect);
        return newList;
    }
}
class Warehouse1 implements Runnable{
    List<Product> list;
    public Warehouse1(List<Product> list) {
      this.list=list;
    }
    @Override
    public void run() {
        Random r=new Random();
        while(true) {
            while(Gobalservlet.count.get()>0){
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
           /* synchronized (Gobalservlet.object){
                while(!Gobalservlet.flag) {
                    try {
                        Gobalservlet.object.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }*/
            for(Product a:list) {
               int change1 = r.nextInt(-5, 5);
                try {
                    int count =Gobalservlet.service.get_stock(a)+change1;
                    //System.out.println("count "+count);
                    if(count>0) {
                        Gobalservlet.service.set_stock(a, count);
                    }else{
                        Gobalservlet.service.set_stock(a,0);
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            System.out.println(Thread.currentThread().getName());
            synchronized (Multi_Warehouse.monitor) {
                Multi_Warehouse.monitor.notify();
            }
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class Aggricate implements Runnable{
    private Warehouse1 warehouse1;
    private  Warehouse1 warehouse2;
    private Warehouse1 warehouse3;
    public Aggricate(Warehouse1 warehouse1,Warehouse1 warehouse2,Warehouse1 warehouse3) {
        this.warehouse1 = warehouse1;
        this.warehouse2=warehouse2;
        this.warehouse3=warehouse3;
    }
    @Override
    public void run() {
        while (true) {
            synchronized (Multi_Warehouse.monitor) {
                try {
                    Multi_Warehouse.monitor.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
           for(int i=0;i<Gobalservlet.list.size();i++){
               System.out.println("product "+i+"stock: "+need_method(i));
           }
        }
    }
    public int need_method (int index){
            Product p1 = warehouse1.list.get(index);
            Product p2 = warehouse2.list.get(index);
            Product p3 = warehouse3.list.get(index);
            int sum=0;
            if(p1.getStock()>0){
                sum=sum+p1.getStock();
            }
            if(p2.getStock()>0){
                sum=sum+p2.getStock();
            }
            if(p3.getStock()>0){
                sum=sum+p3.getStock();
            }
           return sum;

        }

}
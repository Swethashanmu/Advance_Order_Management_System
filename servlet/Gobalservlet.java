package servlet;

import Model.Order;
import Model.Product;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.annotation.WebListener;
import service.ManageService;
import utillity.OrderWorker;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static utillity.Multi_Warehouse.copyList;

@WebListener
public class Gobalservlet implements ServletContextListener {
    public static ManageService service;
    public static HashMap<Integer,Product> list;
    public static PriorityBlockingQueue<Order> priority;
    public static ThreadPoolExecutor thread;
    public static OrderWorker order_worker;
    public static AtomicInteger count;
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            count=new AtomicInteger(0);
            service = new ManageService();
            list = new HashMap<>();
            service.add_product_list(list);
            priority = new PriorityBlockingQueue<>();
            thread = new ThreadPoolExecutor(5, 20, 0, TimeUnit.SECONDS, new LinkedBlockingDeque<>());
            order_worker = new OrderWorker();
            for(int i=0; i<5; i++){
                thread.execute(order_worker);
            }
            service.updat_product();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        thread.shutdownNow();
        System.out.println("Gobalservlet destroyed!");
    }
}


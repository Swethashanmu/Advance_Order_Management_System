package utillity;

import Model.Order;
import servlet.Gobalservlet;

import java.sql.SQLException;

public class OrderWorker implements Runnable{
    @Override
    public void run() {
        while (true) {
            try {
                Order order = Gobalservlet.priority.take();
                process(order);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    private void process(Order order)
            throws SQLException, InterruptedException {
        update("PENDING", order);
        if(Gobalservlet.service.get_status(order.getOrderId()).equals("canceled")){
            return ;
        }
        update("PROCESSING", order);
        if(Gobalservlet.service.get_status(order.getOrderId()).equals("canceled")){
            return ;
        }
        update("CONFIRMED", order);
        Gobalservlet.service.get_reduce(order.getOrderId());
        update("SHIPPED", order);
        update("DELIVERED", order);
    }
    private void update(String status, Order order)
            throws SQLException, InterruptedException {
        Gobalservlet.service.set_status(status, order);
        Thread.sleep(1000*60);
    }
}

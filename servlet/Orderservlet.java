package servlet;

import Model.Order;
import Model.Order_item;
import jakarta.annotation.Priority;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utillity.Multi_Warehouse;
import utillity.OrderWorker;
import utillity.UserContext;
import utillity.UserContextHolder;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/order")
public class Orderservlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       /* Gobalservlet.flag=true;
        synchronized (Gobalservlet.object) {
            Gobalservlet.object.notify();
        }*/
        Gobalservlet.count.getAndDecrement();
        String[] product=req.getParameterValues("productId");
        //List<Integer> productIdList = new ArrayList<>();
        /*for (String id : product) {

            //System.out.println(id);
           // productIdList.add(Integer.parseInt(id));
        }*/
        String prioritystr=req.getParameter("priority");
        Order.priority priority = Order.priority.valueOf(prioritystr);
        UserContext user= UserContextHolder.get();
        System.out.println(user);
        Order order=new Order(priority,user.getId(),"order_placed");
        try {
            Gobalservlet.service.add_order(order);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        for(String id:product) {
            System.out.println("i am running");
            Order_item item = new Order_item(order.getOrderId(),Integer.parseInt(id));
            try {
                Gobalservlet.service.add_item(item);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        Gobalservlet.priority.put(order);
        resp.sendRedirect("order-status?order_id=" + order.getOrderId());

    }
}

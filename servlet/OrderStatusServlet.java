package servlet;
import Model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.ManageService;
import servlet.Gobalservlet;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@WebServlet("/order-status")
public class OrderStatusServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        UUID orderId = UUID.fromString(req.getParameter("order_id"));

        String status = null;
        try {
            status = Gobalservlet.service.get_status(orderId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        List<Integer> list;
        try {
         list = Gobalservlet.service.specific_orderDetail(orderId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        List<Product> pro=new ArrayList<>();
        for(Integer id:list){
            Product product=Gobalservlet.list.get(id);
            if (product != null) {
                pro.add(product);
            }
        }
        for(Product p:pro){
            System.out.println(p.getName());
        }
        int sum;
        try {
            sum=Gobalservlet.service.show_bill(orderId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.setAttribute("orderId", orderId);
        req.setAttribute("product",pro);
        req.setAttribute("status", status);
        req.setAttribute("total",sum);
        req.getRequestDispatcher("order_status.jsp").forward(req, resp);
    }
}


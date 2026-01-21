package servlet;

import Model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utillity.OrderWorker;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

@WebServlet("/add_product")
public class product_add extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pro_name=req.getParameter("pro_name");
        int price=Integer.parseInt(req.getParameter("price"));
        Product pro=new Product(pro_name,price);
        try {
            Gobalservlet.service.Pro_service(pro);
            int id=Gobalservlet.service.get_product_id(pro);
            Gobalservlet.list.put(id,pro);
            //Gobalservlet.service.updat_product();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        resp.getWriter().println("product stored successfully");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String str=req.getParameter("num");
        int new_size=Integer.parseInt(str);
        int current=Gobalservlet.thread.getPoolSize();
        Gobalservlet.thread.setCorePoolSize(current+new_size);
        for(int i=current;i<new_size;i++){
            Gobalservlet.thread.execute(Gobalservlet.order_worker);
        }
    }
}

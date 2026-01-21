package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utillity.Multi_Warehouse;
import utillity.UserContextHolder;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
@WebServlet("/return")
public class Return_servlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Multi_Warehouse.flag=false;
        Gobalservlet.count.getAndDecrement();
        List<UUID> list;
        try {
            System.out.println(UserContextHolder.get().getId());
            list = Gobalservlet.service.show_deliver_order(UserContextHolder.get().getId());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.setAttribute("list",list);
        req.getRequestDispatcher("order_show_return.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String[] product_id=req.getParameterValues("order_uuid");
        for(String id:product_id){
            try {
                Gobalservlet.service.cancel_order(UUID.fromString(id));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        resp.getWriter().println("order cancelled");
    }
}

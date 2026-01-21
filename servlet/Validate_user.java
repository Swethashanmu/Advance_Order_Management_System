package servlet;
import Model.Admin;
import Model.Product;
import Model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utillity.UserContext;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
@WebServlet("/valid")
public class Validate_user extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        System.out.println("i am in servlet");
        String name = req.getParameter("name");
        String password = req.getParameter("password");
        String role = req.getParameter("role");
        if (name == null || password == null || role == null) {
            resp.sendRedirect(req.getContextPath() + "/index.html");
            return;
        }
        try {
            HttpSession session = req.getSession();
            if ("admin".equals(role)) {
                Admin admin = new Admin(name, password);
                if (Gobalservlet.service.validate_admin(admin)) {
                    System.out.println("i am in admin");
                    UserContext userContext = new UserContext(
                            Gobalservlet.service.get_id(admin),
                            name,
                            UserContext.Role.ADMIN
                    );
                    session.setAttribute("USER_CONTEXT", userContext);
                    resp.sendRedirect(req.getContextPath() + "/addProduct.html");
                    return;
                }
            } else if ("user".equals(role)) {
                User user = new User(name, password);
                if (Gobalservlet.service.validate_user(user)) {
                    UserContext userContext = new UserContext(
                            Gobalservlet.service.get_id(user),
                            name,
                            UserContext.Role.USER
                    );
                    System.out.println("user");
                    session.setAttribute("USER_CONTEXT", userContext);
                    List<Product> list=Gobalservlet.service.get_list();
                    req.setAttribute("products", list);
                  /*  Gobalservlet.flag=false;
                    synchronized (Gobalservlet.object) {
                        Gobalservlet.object.notify();
                    }*/
                    Gobalservlet.count.getAndIncrement();
                    RequestDispatcher rd = req.getRequestDispatcher("order.jsp");
                    rd.forward(req, resp);
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/index.html");
        } catch (SQLException e) {
            throw new ServletException("Login failed", e);
        }
    }
}

package servlet;

import Model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utillity.UserContext;
import utillity.UserContextHolder;

import java.io.IOException;
@WebFilter("/*")
public class DoFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession(false);
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = uri.substring(contextPath.length());
        try {
            if (path.equals("/valid") || path.equals("/index.html")) {
                filterChain.doFilter(request, response);
                return;
            }
            if (session == null || session.getAttribute("USER_CONTEXT") == null) {
                response.sendRedirect(request.getContextPath() + "/index.html");
                return;
            }
            UserContext user = (UserContext) session.getAttribute("USER_CONTEXT");
            if (path.startsWith("/admin") && user.getRole() != UserContext.Role.ADMIN) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            if (path.startsWith("/user") && user.getRole() != UserContext.Role.USER) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            UserContextHolder.set(user);
            System.out.println(UserContextHolder.get());
            filterChain.doFilter(request, response);
        } finally {
            UserContextHolder.clear();
        }
    }
}


package utillity;

import Model.User;

public class UserContextHolder {
    public static final ThreadLocal<UserContext> context=new ThreadLocal<>();
    public static void set(UserContext user) {
        context.set(user);
    }
    public static UserContext get() {
        return context.get();
    }
    public static void clear() {
        context.remove();
    }
}

package Model;

public class User {
    private int user_id;
    private String user_name;
    private String passowrd;
    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public String getUser_name() {
        return user_name;
    }
    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getPassowrd() {
        return passowrd;
    }
    public void setPassowrd(String passowrd) {
        this.passowrd = passowrd;
    }

    public User(String user_name, String passowrd) {
        this.user_name = user_name;
        this.passowrd = passowrd;
    }
}

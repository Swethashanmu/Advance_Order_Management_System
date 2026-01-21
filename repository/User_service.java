package repository;

import Model.Admin;
import Model.User;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class User_service {
    Dbconnection con=Dbconnection.getConnection();
    public boolean validate_user(User user) throws SQLException {
        String sql="select * from users_order where name=? and password=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,user.getUser_name());
        pre.setString(2,user.getPassowrd());
        ResultSet result=pre.executeQuery();
        if(result.next()){
            return true;
        }
        return false;
    }
    public int get_id(User user) throws SQLException {
        String sql="select * from users_order where name=? and password=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,user.getUser_name());
        pre.setString(2,user.getPassowrd());
        ResultSet result=pre.executeQuery();
        if(result.next()){
            return result.getInt("user_id");
        }
        return 0;
    }
}

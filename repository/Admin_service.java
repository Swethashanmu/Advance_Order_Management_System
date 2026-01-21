package repository;


import Model.Admin;
import Model.User;
import utillity.UserContextHolder;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Admin_service {
    Dbconnection con= Dbconnection.getConnection();
    public boolean validate_admin(Admin user) throws SQLException {
        String sql="select * from admin where name=? and password=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        UserContextHolder.context.get();
        pre.setString(1,user.getName());
        pre.setString(2,user.getPassword());
        ResultSet res=pre.executeQuery();
        if(res.next()){
            return true;
        }
        return false;
    }
    public int get_id(Admin user) throws SQLException {
        String sql="select * from admin where name=? and password=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,user.getName());
        pre.setString(2,user.getPassword());
        ResultSet result=pre.executeQuery();
        if(result.next()){
            return result.getInt("ad_id");
        }
        return 0;
    }


}

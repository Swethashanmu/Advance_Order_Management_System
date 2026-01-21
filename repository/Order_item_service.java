package repository;

import Model.Order_item;
import Model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order_item_service {
    Dbconnection con=Dbconnection.getConnection();
    public void add_item(Order_item order) throws SQLException {
        String sql="insert into order_items(order_id,product_id,quantity) values (?,?,?)";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setObject(1,order.getOrder_id());
        pre.setInt(2,order.getProduct_id());
        pre.setInt(3,order.getQuantity());
        pre.executeUpdate();
    }
    public List<Integer> specific_orderDetail(UUID id) throws SQLException {
        List<Integer> list=new ArrayList<>();
        String sql="select * from order_items where order_id=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setObject(1,id);
        ResultSet result=pre.executeQuery();
        while(result.next()){
            list.add(result.getInt("product_id"));
        }
        return list;
    }

}

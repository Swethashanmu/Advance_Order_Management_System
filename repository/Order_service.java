package repository;

import Model.Order;
import Model.Product;
import servlet.Gobalservlet;
import utillity.UserContext;
import utillity.UserContextHolder;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order_service {
    Dbconnection con=Dbconnection.getConnection();
    public void set_status(String status, Order order) throws SQLException{
        String sql="update advance_orders set status=? where order_uuid=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,status);
        pre.setObject(2,order.getOrderId());
        pre.executeUpdate();
    }
   /* public int get_id(Order order) throws SQLException {
        String sql="select * from advance_orders where user_id=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setInt(1,order.getUser_id());
       ResultSet result= pre.executeQuery();
       if(result.next()){
           return result.getInt("order_id");
       }
       return 0;
    }*/
  public String get_status(UUID id) throws SQLException{
        String sql="select * from advance_orders where order_uuid=?";
      PreparedStatement pre=con.getConnect().prepareStatement(sql);
      pre.setObject(1,id);
      ResultSet result= pre.executeQuery();
      if(result.next()){
          return result.getString("status");
      }
      return null;
  }
  public void add_order(Order order) throws SQLException{
        String sql="insert into advance_orders(user_id,priority,status,order_uuid) values (?,?::order_priority,?,?)";
      PreparedStatement pre=con.getConnect().prepareStatement(sql);
      pre.setInt(1,order.getUser_id());
      pre.setString(2,order.getP().name());
      pre.setString(3, order.getStatus());
      /*List<Integer> productList = order.getListof_pro_id();
      Integer[] productArray = productList.toArray(new Integer[0]);
      java.sql.Array sqlArray = con.getConnect().createArrayOf("INTEGER", productArray);
      pre.setArray(4, sqlArray);*/
      pre.setObject(4,order.getOrderId());
      pre.executeUpdate();
  }
  public List<UUID> show_order(int user_id) throws SQLException{
      List<UUID> list=new ArrayList<>();
      String sql="select * from advance_orders where user_id=?";
      PreparedStatement pre=con.getConnect().prepareStatement(sql);
      pre.setInt(1,user_id);
      ResultSet result=pre.executeQuery();
      while(result.next()){
          UUID id=(UUID)result.getObject("order_uuid");
          if(Gobalservlet.service.get_status(id).equals("PENDING") || Gobalservlet.service.get_status(id).equals("PROCESSING")) {
              list.add(id);
          }
      }
      return list;
  }
    public List<UUID> show_deliver_order(int user_id) throws SQLException{
        List<UUID> list=new ArrayList<>();
        String sql="select * from advance_orders where user_id=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setInt(1,user_id);
        ResultSet result=pre.executeQuery();
        while(result.next()){
            UUID id=(UUID)result.getObject("order_uuid");
            if(Gobalservlet.service.get_status(id).equals("DELIVERED")){
                list.add(id);
            }
        }
        return list;
    }
  public void cancel_order(UUID order_id) throws SQLException{
      String sql="delete from advance_orders where order_uuid=?";
      PreparedStatement pre=con.getConnect().prepareStatement(sql);
      pre.setObject(1,order_id);
      pre.executeUpdate();
  }
  public int show_bill(UUID order_id) throws SQLException {
      int sum=0;
     String sql="select product_id from order_items where order_id=?";
     PreparedStatement pre=con.getConnect().prepareStatement(sql);
     pre.setObject(1,order_id);
     ResultSet result=pre.executeQuery();
     while(result.next()) {
          sum=sum+get_product_stock(result.getInt("product_id"));
     }
     return sum;
  }
  public int get_product_stock(int pro_id) throws SQLException {
      String sql="select price from product where pro_id=?";
      PreparedStatement pre=con.getConnect().prepareStatement(sql);
      pre.setInt(1,pro_id);
      ResultSet result=pre.executeQuery();
      if(result.next()){
          return result.getInt("price");
      }
      return 0;
  }
}


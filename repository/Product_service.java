package repository;

import Model.Order;
import Model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class Product_service {
    Dbconnection con=Dbconnection.getConnection();
    public void add_product(Product p1) throws SQLException {
       String sql="insert into product(pro_name,price) values(?,?)";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,p1.getName());
        pre.setInt(2,p1.getPrice());
        pre.executeUpdate();
    }
    public int  get_stock(Product pro) throws SQLException {
        String sql="select * from product where pro_name=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,pro.getName());
        ResultSet result=pre.executeQuery();
        if(result.next()){
            return result.getInt("stock");
        }
        return 0;
    }
    public void set_stock(Product pro,int stock) throws SQLException {
        String sql = "UPDATE product SET stock = ? WHERE pro_name = ?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setInt(1,stock);
        pre.setString(2, pro.getName());
        pre.executeUpdate();
    }
    public List<Product> get_allproductlist() throws SQLException {
        List<Product> list=new ArrayList<>();
        String sql="select * from  product";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        ResultSet result=pre.executeQuery();
        while(result.next()){
            Product p1=new Product(result.getString("pro_name"),result.getInt("price"),result.getInt("stock"));
            list.add(p1);
        }
        return list;
    }
    public int get_product_id(Product pro) throws SQLException {
        String sql="select * from product where pro_name=?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setString(1,pro.getName());
        ResultSet result=pre.executeQuery();
        if(result.next()){
            return result.getInt("pro_id");
        }
        return 0;
    }
    public void reduce_stock(int id) throws SQLException {
        String sql = "UPDATE product SET stock = stock - 1 WHERE pro_id = ?";
        PreparedStatement ps = con.getConnect().prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
    public void get_reduce(UUID id) throws SQLException {
        String sql="SELECT oi.product_id FROM order_items oi JOIN  advance_orders o ON o.order_uuid = oi.order_id WHERE o.order_uuid = ?";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        pre.setObject(1,id);
        ResultSet result=pre.executeQuery();
        while(result.next()){
            reduce_stock(result.getInt("product_id"));
        }
    }
    public void add_product_list(HashMap<Integer,Product> arr) throws SQLException {
        String sql="select * from  product";
        PreparedStatement pre=con.getConnect().prepareStatement(sql);
        ResultSet result=pre.executeQuery();
        while(result.next()){
            Product p1=new Product(result.getString("pro_name"),result.getInt("price"),result.getInt("stock"));
            arr.put(result.getInt("pro_id"),p1);
        }
    }

}

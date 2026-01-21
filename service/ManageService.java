package service;

import Model.*;
import repository.*;
import utillity.Multi_Warehouse;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class ManageService {
    private final Admin_service ad_service=new Admin_service();
    private final Product_service pro_service=new Product_service();
    private final User_service user_service=new User_service();
    private final Multi_Warehouse house=new Multi_Warehouse();
    private final Order_service order_service=new Order_service();
    private final Order_item_service item=new Order_item_service();
    public boolean validate_admin(Admin user) throws SQLException {
        return ad_service.validate_admin(user);
    }
    public boolean validate_user(User user) throws SQLException {
        return user_service.validate_user(user);
    }
    public int get_id(Admin user) throws SQLException {
        return ad_service.get_id(user);
    }
    public int get_id(User user) throws SQLException {
        return user_service.get_id(user);
    }
    public void Pro_service(Product pro) throws SQLException {
        pro_service.add_product(pro);
    }
    public void updat_product(){
        house.updat_product();
    }
    public int  get_stock(Product pro) throws SQLException {
        return pro_service.get_stock(pro);
    }
    public void set_stock(Product pro,int stock) throws SQLException {
        pro_service.set_stock(pro,stock);
    }
    public List<Product> get_list() throws SQLException {
        return pro_service.get_allproductlist();
    }
    public void set_status(String status, Order order) throws SQLException {
        order_service.set_status(status,order);
    }
    /*public int get_id(Order order) throws SQLException {
        return order_service.get_id(order);
    }*/
    public String get_status(UUID id) throws SQLException {
        return order_service.get_status(id);
    }
    public void add_order(Order order) throws SQLException {
        order_service.add_order(order);
    }
    public int get_product_id(Product pro) throws SQLException {
        return pro_service.get_product_id(pro);
    }
    public void cancel_order(UUID order_id) throws SQLException {
        order_service.cancel_order(order_id);
    }
    public List<UUID> show_order(int user_id) throws SQLException {
        return order_service.show_order(user_id);
    }
    public List<UUID> show_deliver_order(int user_id) throws SQLException {
        return order_service.show_deliver_order(user_id);
    }
    public void add_item(Order_item order) throws SQLException {
        item.add_item(order);
    }
    public void get_reduce(UUID id) throws SQLException {
        pro_service.get_reduce(id);
    }
    public void add_product_list(HashMap<Integer,Product> arr) throws SQLException {
        pro_service.add_product_list(arr);
    }
    public List<Integer> specific_orderDetail(UUID id) throws SQLException {
        return item.specific_orderDetail(id);
    }
    public int show_bill(UUID order_id) throws SQLException {
        return order_service.show_bill(order_id);
    }
}

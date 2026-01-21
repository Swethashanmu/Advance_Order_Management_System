package Model;

import servlet.Gobalservlet;

import java.sql.SQLException;

public class Product {
    private String name;
    private int product_id;
    private int price;
    private int stock;
    public Product(String name,int price){
        this.name=name;
        this.price=price;
        this.stock=10;
    }
    public Product(String name,int price,int stock){
        this.name=name;
        this.price=price;
        this.stock=stock;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getProduct_id() throws SQLException {
        return Gobalservlet.service.get_product_id(this);
    }
    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }
}

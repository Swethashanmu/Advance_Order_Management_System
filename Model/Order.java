package Model;

import org.apache.catalina.User;

import java.util.List;
import java.util.UUID;

public class Order implements Comparable<Order>{
    private UUID orderId;
   private  int  User_id;
   public enum priority{
       HIGH,
       MEDIUM,
       LOW
   }
   private String status;
   //private List<Integer> listof_pro_id;
   private priority p;

    public Order( priority p, int user_id,String status) {
        this.orderId = UUID.randomUUID();
        //this.listof_pro_id = listof_pro_id;
        this.p = p;
        this.User_id = user_id;
        this.status=status;
    }

    public Order(UUID orderId) {
        this.orderId = orderId;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

   /* public List<Integer> getListof_pro_id() {
        return listof_pro_id;
    }

    public void setListof_pro_id(List<Integer> listof_pro_id) {
        this.listof_pro_id = listof_pro_id;
    }*/

    public int getUser_id() {
        return User_id;
    }

    public void setUser_id(int user_id) {
        User_id = user_id;
    }

    public priority getP() {
        return p;
    }

    public void setP(priority p) {
        this.p = p;
    }

    @Override
    public int compareTo(Order o) {
       return o.p.ordinal()-this.p.ordinal();
    }
}

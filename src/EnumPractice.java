import java.net.SocketOption;
import java.sql.SQLOutput;

public class EnumPractice {
    public static void main(String[] args) {
        Order order= new Order();
        order.orderID=101;
        order.customerName="srushti";

        order.placeOrder();
        System.out.println("order current  status:"+ order.status);

        order.shipOrder();
        System.out.println("order current  status: " + order.status);

        order.deliveOrder();
        System.out.println("order current  status:" + order.status);

        order.cancleOrder();
        System.out.println("order current  status :" + order.status);


    }
}
enum OrderStatus{
    Placed ,
    Shipped ,
    Delivered,
    Cancled
}
class Order{
    int orderID;
    String customerName;
    OrderStatus status;

    public void placeOrder(){
        status = OrderStatus.Placed;
        System.out.println("welcome" + customerName+ "your order"+ orderID+ " has been placed ");
    }
    public void shipOrder(){
        status= OrderStatus.Shipped;
        System.out.println("hey " + customerName + "your order " + orderID+" has been shipped");
    }
    public void deliveOrder(){
        status=OrderStatus.Delivered;
        System.out.println("congrats " + customerName +" your order " + orderID+ "hass been delivered ");
    }
    public void cancleOrder(){
        status=OrderStatus.Cancled;
        System.out.println("regrets ," + customerName+" your order" + orderID +" has been cancled");
    }
}

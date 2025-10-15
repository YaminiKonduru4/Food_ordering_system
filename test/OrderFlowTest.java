import com.foodapp.model.*;
import com.foodapp.repository.InMemoryUserRepository;
import com.foodapp.service.*;
import com.foodapp.patterns.facade.OrderFacade;
import java.util.List;
public class OrderFlowTest {
    public static void main(String[] args){
        InMemoryUserRepository userRepo = new InMemoryUserRepository(); AuthService auth = new AuthService(userRepo);
        User u = auth.register("Bob","bob@example.com"); u.setUpiId("bob@upi");
        MenuItem m = new MenuItem("MI-1","Burger",120);
        OrderService orderService = new OrderService(); DeliveryService ds = new DeliveryService(); OrderFacade facade = new OrderFacade(orderService, ds);
        Order o = facade.placeOrder(u, List.of(m), "UPI", "GPAY", List.of("COMBO"));
        System.out.println("Order placed: " + o.getId() + " status=" + o.getStatus());
    }
}

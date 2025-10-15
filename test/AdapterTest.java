import com.foodapp.patterns.adapter.*;
import com.foodapp.model.User;
public class AdapterTest {
    public static void main(String[] args){
        User u = new User("T-1","Test","t@example.com"); u.setCardNumber("5555666677778884"); u.setUpiId("test@upi");
        PaymentGateway g1 = new com.foodapp.patterns.adapter.CardGatewayAdapter(new VisaProcessor()); g1.pay(100, u);
        PaymentGateway g2 = new com.foodapp.patterns.adapter.CardGatewayAdapter(new MasterCardProcessor()); g2.pay(150, u);
        PaymentGateway g3 = new com.foodapp.patterns.adapter.UpiGatewayAdapter(new GooglePayApi()); g3.pay(50, u);
        PaymentGateway g4 = new com.foodapp.patterns.adapter.UpiGatewayAdapter(new PhonePeApi()); g4.pay(75, u);
    }
}

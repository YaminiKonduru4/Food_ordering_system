import com.foodapp.patterns.decorator.*;
import com.foodapp.model.MenuItem;
import java.util.List;
public class DecoratorTest {
    public static void main(String[] args){
        MenuItem m1 = new MenuItem("MI-1","Pizza",200);
        MenuItem m2 = new MenuItem("MI-2","Coke",50);
        BaseOrder base = new BaseOrder(List.of(m1,m2));
        OrderComponent o = new ExtraCheeseDecorator(base);
        o = new ExtraDrinkDecorator(o);
        System.out.println("Desc: " + o.getDescription());
        System.out.println("Cost: " + o.getCost());
    }
}

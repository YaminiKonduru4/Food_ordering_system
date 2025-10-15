package com.foodapp.patterns.decorator;
import java.util.List;
import com.foodapp.model.MenuItem;
public class BaseOrder implements OrderComponent {
    private final List<MenuItem> items;
    public BaseOrder(List<MenuItem> items){
        this.items = items;
    }
    @Override public String getDescription(){
        StringBuilder sb=new StringBuilder();
        for(MenuItem m: items){
            sb.append(m.getName()).append(", ");
        }
        return sb.toString();
    }
    @Override public double getCost(){
        return items.stream().mapToDouble(MenuItem::getPrice).sum();
    }
}

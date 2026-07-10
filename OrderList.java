import java.util.ArrayList;

public class OrderList {
	
	ArrayList <Order> orders = new ArrayList<Order>();
	
	public void addOrder(Order order) {
		orders.add(order);
	}
	
	public int getTotalCost() {
		int sum = 0;
		for(Order o : orders) {
			sum += o.getOrderCost();
		}
		return sum;
	  
	}
	
	public int getTotalRevenue() {
		int sum = 0;
		for(Order o: orders) {
			sum += o.getOrderRevenue();
		}
		return sum;
	}

}

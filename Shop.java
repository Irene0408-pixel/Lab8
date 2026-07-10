
public class Shop {
	
	private OrderList orderList;
	
	public Shop() {
		orderList = new OrderList();
	}
	
	public void addOrder(Fruit fruit,int number) {
		Order newOrder = new Order(fruit,number);
		orderList.addOrder(newOrder);
	}

	public String getReport() {
		int totalCost = orderList.getTotalCost();
		int totalRevenue = orderList.getTotalRevenue();
		int profit = totalRevenue - totalCost;
		
		String report ="Total revenue: " + totalRevenue +
				       "\nTotal cost: " + totalCost +
				       "\nTotal profit: " + profit;
		return report;
	}

}

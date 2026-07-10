import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Tester {

	public static void main(String[] args) {
		Fruit apple = new Fruit("apple",10,15);
		Fruit banana = new Fruit("banana",5,10);
		Fruit orange = new Fruit("orange",20,35);
		Shop shop = new Shop();
		
		try {
			File salesData = new File("salesData.txt");
			
			Scanner reader = new Scanner(salesData);
			
			String[] items = reader.nextLine().split(" ");
			
			while(reader.hasNextLine()) {
				String[]buyNumbers = reader.nextLine().split(" ");
				
				for(int i=0;i<items.length;i++) {
					String itemName = items[i];
					int num = Integer.parseInt(buyNumbers[i]);
					
					switch(itemName) {
					case "apple":
						shop.addOrder(apple,num);
						break;
					case "banana":
						shop.addOrder(banana,num);
						break;
					case "orange":
						shop.addOrder(orange,num);
						break;
						
					}
				}
			}
			reader.close();
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
		String report = shop.getReport();
		System.out.println(report);
		
		try {
			String writeFileName ="shop_report.txt";
			
			FileWriter myWriter = new FileWriter(writeFileName);
			
			myWriter.write(report);
			
			myWriter.close();
			System.out.printf("Report has been written to %s\n",writeFileName);
			
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}

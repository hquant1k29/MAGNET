public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner s = new Scanner(System.in);
		
    int number = numItems(s, "Enter How Many Items: ");
		
    FoodInventory foodInventory = new FoodInventory(number);
		
    fillInventory(foodInventory,s);
		
    s.close();
		
    System.out.println(foodInventory.toString());
		

	}


}
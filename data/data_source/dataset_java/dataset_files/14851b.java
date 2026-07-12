public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Scanner reader = new Scanner(System.in);
		
    int amount = retrieveInteger(reader, "Enter How Many Items: ");
		
    Inventory inventory = new Inventory(amount);
		
    fillInventory(inventory, reader);
		
    reader.close();
		
    System.out.println(inventory.toString());
		

	}


}
public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner scanner = new Scanner(System.in);
		
    System.out.print("Enter number of items: ");
		
    int numberOfItems = scanner.nextInt();
		    Grocery grocery = new Grocery(numberOfItems);
		    for (int i = 0;
		 i < numberOfItems;
		 i++)  {
		
        System.out.print("Enter Item " + (i + 1) + " : ");
			
        String item = scanner.next();
			
        if (!grocery.addItem(item))  {
			
            System.out.println("Duplicate item found");
				
            System.exit(0);
				
        
			}
    
		}    scanner.close();
		
    System.out.println(grocery);
		

	}


}
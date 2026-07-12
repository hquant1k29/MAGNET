public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner inputReader = new Scanner(System.in);
		
    int numberofItems = 0;
		
    System.out.print ("Enter number of items: ");
		
    while(!inputReader.hasNextInt()) {
		
        System.out.println("You did not enter a number");
			
        inputReader.nextLine();
			
    
		}
    numberofItems = inputReader.nextInt();
		
    Grocery grocery = new Grocery(numberofItems);
		
    inputReader.nextLine();
		 // consume newline left-over
    for(int i = 0;
		 i < numberofItems;
		 i++) {
		
        System.out.print ("Enter Item "+(i+1)+" : ");
			
        String item = inputReader.nextLine();
			
        if (!grocery.addItem(item)) {
			
            System.out.println("Duplicate item detected!");
				
            System.exit(0);
				
        
			}
    
		}
    inputReader.close();
		
    System.out.println(grocery);
		

	}


}
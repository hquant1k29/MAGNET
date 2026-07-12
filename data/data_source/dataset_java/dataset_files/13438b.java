public class GPTCloneBench  {

public static void main(String[] args) {
	
    Console console = System.console();
		
    int numberOfFruits = Integer.parseInt(console.readLine("Enter how many fruits: "));
		
    Grocery grocery = new Grocery(numberOfFruits);
		
    for (int i = 0;
		 i < numberOfFruits;
		 i++)  {
		
        String fruit = console.readLine("Enter fruit " + (i + 1) + ": ");
			
        if (!grocery.addItem(fruit)) {
			
            System.out.println("Duplicate fruit!");
				
            System.exit(0);
				
        
			}
    
		}
    System.out.println(grocery);
		

	}


}
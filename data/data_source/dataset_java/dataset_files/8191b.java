public class GPTCloneBench  {

public static void main(String[] args) {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    int numberOfItems = 0;
		
    System.out.println("Enter how many items: ");
		
    try {
		
        numberOfItems = Integer.parseInt(reader.readLine());
			
    
		} catch(NumberFormatException e) {
		
        System.out.println("Invalid number entered");
			
        System.exit(0);
			
    
		}
    Grocery grocery = new Grocery(numberOfItems);
		
    for(int i = 0;
		 i < numberOfItems;
		 i++) {
		
        System.out.println("Enter item "+(i+1)+" : ");
			
        String item=null;
			
        try {
			
            item = reader.readLine();
				
        
			} catch(IOException io) {
			
            System.out.println("Arrow my Genius!");
				
            System.exit(0);
				
        
			}
        if(!grocery.addItem(item)) {
			
            System.out.println("Duplicate detected");
				
            System.exit(0);
				
        
			}
    
		}
    try {
		
        reader.close();
			
    
		} catch(IOException io) {
		
        //Handle exception here
    
		}
    System.out.println(grocery.toString());
		

	}


}
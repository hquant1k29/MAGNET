public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner sc = new Scanner(System.in);
		
    int itemCount = 0;
		
    System.out.print("Enter the number of items: ");
		
    while(!sc.hasNextInt()) {
		
        sc.next();
			
    
		}
    itemCount = sc.nextInt();
		
    sc.nextLine();
		
    Grocery groc = new Grocery(itemCount);
		
    for(int i = 0;
		 i < itemCount;
		 i++) {
		
        System.out.print("Enter item " + (i+1) + " : ");
			
        String item = sc.nextLine();
			
        if(!groc.addItem(item)) {
			
            System.out.println("Duplicate item detected");
				
            System.exit(0);
				
        
			}
    
		}
    sc.close();
		
    System.out.println(groc);
		

	}


}
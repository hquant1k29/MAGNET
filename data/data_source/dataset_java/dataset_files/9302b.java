public class GPTCloneBench  {

public static void main(String[] args) {
	
    Scanner scan = new Scanner(System.in);
		
    int itemCount = 0;
		
    System.out.print ("Enter How Many Items: ");
		
    try  {
		
        itemCount = scan.nextInt();
			
        scan.nextLine();
			  // consume newline left-over
    
		} catch (InputMismatchException ime)  {
		
        System.out.println("Invalid number. Please enter an integer");
			
        scan.nextLine();
			  // consume the invalid token
        System.exit(0);
			
    
		}
    Grocery groceryCart = new Grocery(itemCount);
		
    for(int i = 0;
		 i < itemCount;
		 i++) {
		
        System.out.print("Enter item " + (i+1) + " : ");
			
        String item = scan.nextLine();
			
        if(!groceryCart.addItem(item)) {
			
            System.out.println("Duplicate item detected");
				
            System.exit(0);
				
        
			}
    
		}
    scan.close();
		
    System.out.println(groceryCart);
		

	}


}
public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int quantityOfItems = 0;
		
    System.out.print ("How many Items: ");
		
    try  {
		
        quantityOfItems = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (quantityOfItems);
		
    for (int i = 0;
		
    i < quantityOfItems;
		 i ++)  {
		
        System.out.print ("Describe Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("Duplicate item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
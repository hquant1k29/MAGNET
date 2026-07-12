public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int numOfItems = 0;
		
    System.out.print ("How Many Items Do You Need? : ");
		
    try  {
		
        numOfItems = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (numOfItems);
		
    for (int i = 0;
		
    i < numOfItems;
		 i ++)  {
		
        System.out.print ("Please provide the " + (i + 1) + " item : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("The first item was a duplicate!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
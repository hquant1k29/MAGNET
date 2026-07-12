public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int numOfItems = 0;
		
    System.out.print ("Enter Number of Items to be Entered: ");
		
    try  {
		
        numOfItems = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("The item entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (numOfItems);
		
    for (int i = 0;
		
    i < numOfItems;
		 i ++)  {
		
        System.out.print ("Enter Grocery for Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("A Duplicate Item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
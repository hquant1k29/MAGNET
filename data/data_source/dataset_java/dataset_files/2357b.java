public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int numItems = 0;
		
    System.out.print ("Give The Amount of Items: ");
		
    try  {
		
        numItems = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (numItems);
		
    for (int i = 0;
		
    i < numItems;
		 i ++)  {
		
        System.out.print ("Name Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("Repetition Of Item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
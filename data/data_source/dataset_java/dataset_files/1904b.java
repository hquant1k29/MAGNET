public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int amountOfItems = 0;
		
    System.out.print ("Specify the Amount of Items: ");
		
    try  {
		
        amountOfItems = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (amountOfItems);
		
    for (int i = 0;
		
    i < amountOfItems;
		 i ++)  {
		
        System.out.print ("Input Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("Duplicated Item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
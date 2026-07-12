public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    int numOfItems = 0;
		
    System.out.print ("Please Specify the Number of Items: ");
		
    try  {
		
        numOfItems = Integer.parseInt (sc.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (numOfItems);
		
    for (int i = 0;
		
    i < numOfItems;
		 i ++)  {
		
        System.out.print ("Input Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (sc.nextLine ()))  {
			
            System.out.println ("Duplicate Item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    sc.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
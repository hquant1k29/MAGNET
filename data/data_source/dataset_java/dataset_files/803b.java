public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int objectQuantity = 0;
		
    System.out.print ("Enter The Number of Goods: ");
		
    try  {
		
        objectQuantity = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (objectQuantity);
		
    for (int i = 0;
		
    i < objectQuantity;
		 i ++)  {
		
        System.out.print ("Name Good " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("Same Item Detected!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
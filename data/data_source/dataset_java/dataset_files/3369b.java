public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner scan = new Scanner (System.in);
		
    int amountGoods = 0;
		
    System.out.print ("Specify The Amount of Goods: ");
		
    try  {
		
        amountGoods = Integer.parseInt (scan.nextLine ().trim ());
			
    
		} catch (NumberFormatException e)  {
		
        System.out.print ("Number of items you entered is invalid!");
			
        System.exit (0);
			
    
		}
    Grocery grocery = new Grocery (amountGoods);
		
    for (int i = 0;
		
    i < amountGoods;
		 i ++)  {
		
        System.out.print ("Tell About Item " + (i + 1) + " : ");
			
        if (! grocery.addItem (scan.nextLine ()))  {
			
            System.out.println ("Duplication Detectod!");
				
            System.exit (0);
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
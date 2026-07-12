public class GPTCloneBench  {

public static void main (String [] args)  {
	 
    Scanner scan = new Scanner (System.in);
		
    int numOfItems = 0;
		
    System.out.print ("Enter How Many Items: ");
		 
    try  {
		 
        numOfItems = Integer.parseInt (scan.nextLine ().trim ());
			 
    
		} catch (NumberFormatException e)  {
		 
        System.out.print ("Number of items you entered is invalid!");
			 
        System.exit (0);
			 
    
		}
    ArrayList<String> itemList = new ArrayList<String>();
		
    Grocery grocery = new Grocery (numOfItems);
		
    for (int i = 0;
		
    i < numOfItems;
		 i ++)  {
		
        System.out.print ("Enter Item " + (i + 1) + " : ");
			
        String item = scan.nextLine ();
			 
        if (itemList.contains(item))  {
			
            System.out.println ("First Item Duplicate Detected!");
				
            System.exit (0);
				 
        
			} else  {
			
            itemList.add(item);
				
            grocery.addItem(itemList.get(i));
				
        
			}
    
		}
    scan.close ();
		
    System.out.println (grocery.toString ());
		

	}


}
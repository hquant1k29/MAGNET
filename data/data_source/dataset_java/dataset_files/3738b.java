public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.unshift (1, 1.01);
		
    list.unshift (2, 2.02);
		
    list.unshift (3, 3.03);
		
    list.unshift (4, 4.04);
		
    list.unshift (5, 5.05);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link deletedLink = list.shift ();
			
        System.out.print ("deleted: ");
			
        deletedLink.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
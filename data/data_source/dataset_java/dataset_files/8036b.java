public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.insertBefore (1, 1.01, 0);
		
    list.insertBefore (2, 2.02, 1);
		
    list.insertBefore (3, 3.03, 2);
		
    list.insertBefore (4, 4.04, 3);
		
    list.insertBefore (5, 5.05, 4);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link deletedLink = list.removeAtIndex (0);
			
        System.out.print ("deleted: ");
			
        deletedLink.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
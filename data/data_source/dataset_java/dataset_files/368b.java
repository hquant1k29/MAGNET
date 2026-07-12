public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.enqueue (1, 1.01);
		
    list.enqueue (2, 2.02);
		
    list.enqueue (3, 3.03);
		
    list.enqueue (4, 4.04);
		
    list.enqueue (5, 5.05);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link deletedLink = list.dequeue ();
			
        System.out.print ("deleted: ");
			
        deletedLink.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
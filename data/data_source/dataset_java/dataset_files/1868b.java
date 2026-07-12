public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.addAtTail (1, 1.01);
		
    list.addAtTail (2, 2.02);
		
    list.addAtTail (3, 3.03);
		
    list.addAtTail (4, 4.04);
		
    list.addAtTail (5, 5.05);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link deletedLink = list.removeTail ();
			
        System.out.print ("deleted: ");
			
        deletedLink.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
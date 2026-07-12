public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.insertAtTail (1, 1.01);
		
    list.insertAtTail (2, 2.02);
		
    list.insertAtTail (3, 3.03);
		
    list.insertAtTail (4, 4.04);
		
    list.insertAtTail (5, 5.05);
		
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
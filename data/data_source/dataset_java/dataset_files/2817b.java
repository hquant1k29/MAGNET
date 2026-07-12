public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.insertAtHead (1, 1.01);
		
    list.insertAtHead (2, 2.02);
		
    list.insertAtHead (3, 3.03);
		
    list.insertAtHead (4, 4.04);
		
    list.insertAtHead (5, 5.05);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link deletedLink = list.removeHead ();
			
        System.out.print ("deleted: ");
			
        deletedLink.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
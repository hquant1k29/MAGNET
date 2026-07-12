public class GPTCloneBench  {

public static void main (String [] args)  {
	
    LinkList list = new LinkList ();
		
    list.insertElement (1, 1.01);
		
    list.insertElement (2, 2.02);
		
    list.insertElement (3, 3.03);
		
    list.insertElement (4, 4.04);
		
    list.insertElement (5, 5.05);
		
    list.printList ();
		
    while (! list.isEmpty ())  {
		
        Link node = list.deleteElement ();
			
        System.out.print ("deleted element: ");
			
        node.printLink ();
			
        System.out.println ("");
			
    
		}
    list.printList ();
		

	}


}
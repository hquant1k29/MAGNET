public class GPTCloneBench  {

public Node reverse (Node previous, Node current)  {
	
    if (previous == null)  {
		
        return null;
			
    
		} else if (previous.equals (head))  {
		
        previous.setNext (null);
			
    
		} else if (current == null)  {
		
        head = previous;
			
        return head;
			
    
		} else  {
		
        Node temp = current.getNext ();
			
        current.setNext (previous);
			
        reverse (current, temp);
			
    
		}
    return null;
		

	}


}
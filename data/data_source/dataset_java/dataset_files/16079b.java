public class GPTCloneBench  {

public Node reverse (Node previous, Node current)  {
	
    if (previous != null)  {
		
        if (previous == head) previous.setNext (null);
			
        if (current != null)  {
			
            Node temp = current.getNext ();
				
            current.setNext (previous);
				
            reverse (current, temp);
				
        
			} else  {
			
            head = previous;
				
        
			}
    
		}
    return null;
		

	}


}
public class GPTCloneBench  {

public Node reverse (Node previous, Node current)  {
	
    if (previous == null) return null;
		
    else if (current == null)  {
		
        previous.setNext (null);
			
        head = previous;
			
        return null;
			
    
		} else  {
		
        Node temp = current.getNext ();
			
        current.setNext (previous);
			
        reverse (current, temp);
			
        return null;
			
    
		}

	}


}
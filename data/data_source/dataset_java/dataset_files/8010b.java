public class GPTCloneBench  {

public Node reverse (Node previous, Node current)  {
	
    if (previous == null) return null;
		
    if (current == null)  {
		
        if (previous == head) previous.setNext (null);
			
        head = previous;
			
    
		} else  {
		
        Node temp = current.getNext ();
			
        current.setNext (previous);
			
        reverse (current, temp);
			
    
		}
    return previous;
		

	}


}
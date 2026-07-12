public class GPTCloneBench  {

public Node reverse(Node previous, Node current)  {
	
    if (previous == null) return null;
		
    Node temp;
		
    if (previous.equals(head))  {
		
        previous.setNext(null);
			
    
		}
    if (current == null)  {
		
        head = previous;
			
    
		} else  {
		
        temp = current.getNext();
			
        current.setNext(previous);
			
        reverse(current, temp);
			
    
		}
    return head;
		

	}


}
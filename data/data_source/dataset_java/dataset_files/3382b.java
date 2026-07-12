public class GPTCloneBench  {

public Node reverse (Node first, Node second)  {
	
    if (first == null) return null;
		
    if (first.equals (head)) first.setNext (null);
		
    if (second == null)  {
		
        head = first;
			
        return head;
			
    
		} else  {
		
        Node temp = second.getNext ();
			
        second.setPrevious (first);
			
        reverse (second, temp);
			
    
		}
    return null;
		

	}


}
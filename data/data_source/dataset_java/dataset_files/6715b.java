public class GPTCloneBench  {

 public Node reverse (Node prev, Node curr)  {
	
    if (prev == null)  {
		
        return null;
			
    
		} 
    if (prev.equals(head))   {
		
        prev.setNext(null);
			
    
		} 
    if (curr == null)  {
		
        head = prev;
			
        return head;
			
    
		} 
    Node temp = curr.getNext();
		
    curr.setNext(prev);
		
    reverse(curr, temp);
		
    return null;
		

	}


}
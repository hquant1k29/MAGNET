public class GPTCloneBench  {

// Implementation 1 
Node reverse (Node n, Node p)  {
	
    if (n == null)  {
		
      return null;
			
    
		}
    Node current = n;
		
    Node prev = p;
		
    Node next;
		
    while (current != null)  {
		
        next = current.next;
			
        current.next = prev;
			
        prev = current;
			 
        current = next;
			
    
		}
    n = prev;
		
    return n;
		

	}


}
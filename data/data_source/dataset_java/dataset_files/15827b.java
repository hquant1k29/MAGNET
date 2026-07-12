public class GPTCloneBench  {

 Node iterativeReverse(Node n)  {
	
    if (n == null) 
        return null;
		
 
    Node curr = n;
		
    Node prev = null;
		
 
    while (curr != null)  {
		
        Node next = curr.next;
			
        curr.next = prev;
			
        prev = curr;
			
        curr = next;
			
    
		}
 
    return prev;
		

	} 


}
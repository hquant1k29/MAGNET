public class GPTCloneBench  {

public K remove()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    Node nextNode = head.next;
		
    if (nextNode != null)  {
		
        nextNode.prev = null;
			
        head = nextNode;
			   
    
		} else  {
		
        head = null;
			
        tail = null;
			
    
		}
    return val;
		

	}


}
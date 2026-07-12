public class GPTCloneBench  {

 public K remove()  {
	
    if (head == null)  {
		
        return null;
			
    
		}
 
    K val = head.value;
		
    if (head.next == null)  {
		
        head = null;
			
        tail = null;
			
        return val;
			
    
		}
 
    Node secondNode = head.next;
		
    head = null;
		
    secondNode.prev = null;
		
    head = secondNode;
		
    return val;
		

	}


}
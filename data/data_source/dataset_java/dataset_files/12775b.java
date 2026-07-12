public class GPTCloneBench  {

public K remove()  {
	
    if (head == null)  {
		
        return null;
			
    
		}
    K val = head.value;
		
    Node oldHead = head;
		
    head = oldHead.next;
		
    if (head != null)  {
		
        head.prev = null;
			
    
		} else  {
		
        tail = null;
			
    
		}
    return val;
		

	}


}
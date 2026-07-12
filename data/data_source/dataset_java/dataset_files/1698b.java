public class GPTCloneBench  {

public K remove()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    if (tail == head)  {
		
        head = null;
			
        tail = null;
			
    
		} else  {
		
        head = head.next;
			
        head.prev = null;
			
    
		}
    return val;
		

	}


}
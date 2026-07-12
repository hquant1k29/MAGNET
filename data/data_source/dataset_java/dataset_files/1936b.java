public class GPTCloneBench  {

public K remove ()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    if (head.next == null)  {
		
        head = null;
			
        tail = null;
			
    
		} else  {
		
        head = head.next;
			
        head.next.prev = null;
			
    
		}
    return val;
		

	}


}
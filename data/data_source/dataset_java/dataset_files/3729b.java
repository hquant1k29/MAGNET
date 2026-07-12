public class GPTCloneBench  {

public K remove ()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    if (head.next == null)  {
		
        head = tail = null;
			
    
		} else  {
		
        head = head.next;
			
        head.prev = null;
			
    
		}
    return val;
		

	}


}
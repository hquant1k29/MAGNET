public class GPTCloneBench  {

public K remove()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    if (head.next != null) {
		
        head = head.next;
			
        head.prev = null;
			
    
		}
    else  {
		
        head = tail = null;
			
    
		}
    return val;
		

	}


}
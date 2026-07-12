public class GPTCloneBench  {

public K remove()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    if (head.next != null)  {
		
        head.next.prev = null;
			
        head = head.next;
			
    
		} else  {
		
        head = tail = null;
			
    
		}
    return val;
		

	}


}
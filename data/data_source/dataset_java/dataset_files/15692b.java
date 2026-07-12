public class GPTCloneBench  {

public K remove()  {
	
    if (head != null)  {
		
        K val = head.value;
			
        if (head.next != null)  {
			
            head = head.next;
				
            head.prev = null;
				
        
			} else  {
			
            head = null;
				
            tail = null;
				
        
			}
        return val;
			
    
		}
    return null;
		

	}


}
public class GPTCloneBench  {

public K remove()  {
	
    K val = null;
		
    if (head != null)  {
		
        val = head.value;
			
        head = head.next;
			
    
		}
    if (head != null) {
		
        head.prev = null;
			
    
		}else {
		
        tail = null;
			
    
		}
    return val;
		

	}


}
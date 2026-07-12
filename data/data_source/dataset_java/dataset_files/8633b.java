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
 
    Node temp = head;
		
    temp.next = null;
		
    head = head.next;
		
    head.prev = null;
		
    temp = null;
		 // deallocating memory
 
    return val;
		

	}


}
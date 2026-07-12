public class GPTCloneBench  {

 public K remove ()  {
	 if (head != null) 
     {
		
        K value = head.value;
			
        if (head == tail) 
         {
			
            head = null;
				
            tail = null;
				
        
			}
        else 
         {
			
            head = head.next;
				
            head.prev = null;
				
        
			}
        return value;
			
    
		}
    return null;
		

	}


}
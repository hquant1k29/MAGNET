public class GPTCloneBench  {

 public K remove ()  {
	if (head == null) 
    {
		
      return null;
			 
   
		}
   else 
    {
		
      K val = head.value;
			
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
      return val;
			
   
		} 

	}


}
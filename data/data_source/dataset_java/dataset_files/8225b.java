public class GPTCloneBench  {

 public K remove ()  {
	K result = null;
		
   if (head != null) 
    {
		
       result = head.value;
			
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
   
		} 
   return result;
		

	}


}
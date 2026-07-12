public class GPTCloneBench  {

 public K remove ()  {
	K deletedValue;
		
   if(head == null)  
    {
		
       deletedValue = null;
			
   
		} 
   else 
    {
		 
      deletedValue = head.value;
			 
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
   return deletedValue;
		

	}


}
public class GPTCloneBench  {

 public K remove ()  {
	K valueToRemove;
		
   if (head == null) 
    {
		 
      valueToRemove = null;
			 
   
		} 
   else 
    {
		 
      valueToRemove = head.value;
			 
      if (head.next == null) 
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
   return valueToRemove;
		

	}


}
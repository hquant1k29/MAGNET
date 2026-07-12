public class GPTCloneBench  {

 public K remove ()  {
	K valueReturn;
		
   if(head == null) 
    {
		
       valueReturn = null;
			
   
		}
   else 
    {
		
       valueReturn = head.value;
			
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
   return valueReturn;
		

	}


}
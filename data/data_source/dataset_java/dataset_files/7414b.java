public class GPTCloneBench  {

 public K remove ()  {
	K val;
		
   if (head == null) return null;
		 
   else
    {
		
       val = head.value;
			 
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
       return val;
			
   
		}  

	}


}
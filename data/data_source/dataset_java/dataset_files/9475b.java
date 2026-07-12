public class GPTCloneBench  {

 public K remove ()  {
	K element = null;
		 
   if (head != null) 
    {
		 
       element = head.value;
			 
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
   return element;
		 

	}


}
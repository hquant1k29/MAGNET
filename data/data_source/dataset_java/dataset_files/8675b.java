public class GPTCloneBench  {

 public K remove ()  {
	K removedVal = null;
		
   if (head != null)
    {
		
       removedVal = head.value;
			
       if (head == tail)  {
			
           head = null;
				
           tail = null;
				
       
			}
       else  {
			
           head = head.next;
				
           head.prev = null;
				
       
			}
   
		}
   return removedVal;
		

	}


}
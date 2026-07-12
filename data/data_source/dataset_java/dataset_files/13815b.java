public class GPTCloneBench  {

 public ListNode switchPairs ()  {
	
	if (this == null || this.next == null) 
	    return this;
		
	ListNode top = this.next;
		
	ListNode current = this;
			while (current != null && current.next != null)  {
		
	    ListNode temp = current;
			 
	    current = current.next;
			
	    temp.next = current.next;
			 
	    current.next = temp;
			
	    if (temp.next != null)  {
			
		current = temp.next;
				
	    
			}
	    System.out.println ("@@@ " + this.toString ());
			
	
		}
	return top;
		 

	}


}
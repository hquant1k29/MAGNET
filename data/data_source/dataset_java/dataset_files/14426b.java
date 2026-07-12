public class GPTCloneBench  {

 public ListNode switchPairs ()  {
	
	if (this == null || this.next == null) 
	    return this;
		
	ListNode current = this;
		 
	ListNode top = this.next;
		 	while(current != null && current.next != null)  {
		 
	    ListNode temp = current.next;
			 
	    current.next = temp.next;
			 
	    temp.next = current;
			 
	    current = current.next;
			 
	    System.out.println("@@@ " + this.toString());
				
		} 
	return top;
		

	}


}
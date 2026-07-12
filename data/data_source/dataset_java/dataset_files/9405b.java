public class GPTCloneBench  {

 public ListNode switchPairs ()  {
	
	if (this == null || this.next == null) 
	    return this;
			ListNode first = this;
		
	ListNode second = first.next;
		
	ListNode head = this.next;
			while(first != null && second != null) {
		
	    ListNode third = second.next;
			
	    second.next = first;
			
	    first.next = third;
			
	    first = third;
			
	    if(first != null) {
			
		second = first.next;
				
	    
			}  
	
		}	return head;
		

	}


}
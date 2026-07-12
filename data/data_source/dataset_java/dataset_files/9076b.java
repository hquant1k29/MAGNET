public class GPTCloneBench  {

 public ListNode switchPairs ()  {
	
	if (this == null || this.next == null)
	    return this;
			ListNode first = this, second = first.next;
		
	ListNode head = this.next;
			do {
		
	    ListNode temp = second.next;
			
	    second.next = first;
			
	    first.next = temp;
				    if(temp == null) {
			
		break;
				
	    
			}
	    first = temp;
			
	    second = first.next;
				
		} while (second != null);
			return head;
		 

	}


}
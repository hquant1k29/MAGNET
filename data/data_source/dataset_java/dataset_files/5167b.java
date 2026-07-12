public class GPTCloneBench  {

public ListNode switchPairs ()  {
	
    if (this == null || this.next == null) return this;
		
    ListNode top = this.next;
		
    ListNode first = this;
		
    ListNode second = first.next;
		
    do  {
		
        ListNode fourth  = second.next;
			
        first.next = fourth;
			 
        second.next = first;
			
        System.out.println ("@@@ " + this.toString ());
			
        if (fourth != null)  {
			
            second.next.next = fourth.next;
				
            first = fourth;
				
            second = first.next;
				
        
			}
    
		} while (fourth != null && first != null && second != null);
		
    return top;
		

	}


}
public class GPTCloneBench  {

public ListNode switchPairs()  {
	
    if(this == null || this.next == null)  {
		
        return this;
			
    
		}
    ListNode top = this.next;
		
    ListNode first = this;
		
    ListNode second = top;
		
    while(second != null)  {
		
        ListNode next = second.next;
			
        second.next = first;
			
        first.next = next;
			
        first = next;
			
        if(first != null)  {
			
            second.next.next = first.next;
				
            second = first.next;
				
        
			}
        System.out.println ("@@@ " + this.toString());
			
    
		}
    return top;
		

	}


}
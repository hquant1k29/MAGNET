public class GPTCloneBench  {

public ListNode switchPairs()  {
	
    if(this == null || this.next == null) return this;
		
    ListNode top = this.next;
		
    ListNode first = this;
		
    ListNode second = first.next;
		
    ListNode tmp;
		
    while(first != null && second != null)  {
		
        tmp = second.next;
			
        second.next = first;
			
        first = tmp;
			
        if(tmp != null)  {
			
            second.next.next = tmp.next;
				
            second = tmp.next;
				
        
			}
        System.out.println ("@@@ " + this.toString());
			
    
		}
    return top;
		

	}


}
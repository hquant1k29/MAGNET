public class GPTCloneBench  {

public ListNode switchPairs()  {
	
    if (this == null || this.next == null)  {
		
        return this;
			
    
		}
    ListNode top = this.next;
		
    ListNode first = this, second = top;
		
    while(first != null && second != null)  {
		
        ListNode third = second.next;
			
        second.next = first;
			
        first.next  = third != null ? third : second;
			
        first = third;
			
        second = first != null ? first.next : null;
			
        System.out.println ("@@@ " + this.toString());
			
    
		}
    return top;
		

	}


}
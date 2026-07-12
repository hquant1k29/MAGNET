public class GPTCloneBench  {

 	public ListNode switchPairs()  {
	
    if (this == null || this.next == null) return this;
		
    ListNode top = this.next;
		
    ListNode first = this;
		
    ListNode second = first.next;
		
    while (first != null && second != null)  {
		
        ListNode third  = second.next;
			
        first.next = second.next;
			
        second.next = first;
			
        first = third;
			
        System.out.println("!!!" + this.toString());
			
        if (first != null)  {
			
            second.next.next = first.next;
				
            second = first.next;
				
        
			}
    
		} 
    return top;
		

	}


}
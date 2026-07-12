public class GPTCloneBench  {

 Node reverseList(Node head) {
	
    Node curr = head;
		
    Node prev = null;
		
    while(curr!=null)
     {
		
        Node next  = curr.next;
			
        curr.next = prev;
			
        prev = curr;
			
        curr = next;
			
    
		}
    head= prev;
		
    return head;
		

	}


}
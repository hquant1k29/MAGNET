public class GPTCloneBench  {

 Node reverseLinkedListIter(Node head)  {
	
    // Initialize current, previous and
    // next pointers
    Node current = head;
		
    Node prev = null, next = null;
		
 
    while (current != null)  {
		
        // Store next
        next = current.next;
			
 
        // Reverse current node's pointer
        current.next = prev;
			
 
        // Move pointers one position ahead.
        prev = current;
			
        current = next;
			
    
		}
    head = prev;
		
    return head;
		

	}


}
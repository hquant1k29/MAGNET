public class GPTCloneBench  {

 Node reverseLinkedList(Node head)  {
	
    if (head == null || head.next == null)
        return head;
		
 
    Node next = head.next;
		
    head.next = null;
		
 
    Node rest = reverseLinkedList(next);
		
    next.next = head;
		
 
    return rest;
		

	}


}
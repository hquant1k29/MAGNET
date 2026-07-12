public class GPTCloneBench  {

Node reverse(Node head, Node prev)  {
	
    Node temp;
		
    while (head != null)  {
		
        temp = head.next;
			
        head.next = prev;
			
        prev = head;
			
        head = temp;
			
    
		}
    return prev;
		

	}


}
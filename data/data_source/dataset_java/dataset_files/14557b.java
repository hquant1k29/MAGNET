public class GPTCloneBench  {

Node reverse(Node current, Node prev)  {
	
    Node first = current;
		
    Node second = prev;
		
    while (first != null)  {
		
        Node temp = first.next;
			
        first.next = second;
			
        second = first;
			
        first = temp;
			
    
		}
    return second;
		

	}


}
public class GPTCloneBench  {

Node reverse(Node current, Node previous)  {
	
    while (current != null)  {
		
        Node nextNode = current.next;
			
        current.next = previous;
			
        previous = current;
			
        current = nextNode;
			
    
		}
    return previous;
		

	}


}
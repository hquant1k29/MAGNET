public class GPTCloneBench  {

Node reverse(Node current, Node previous)  {
	
    if (current == null) return previous;
		
    Node nextNode = current.next;
		
    current.next = previous;
		
    return reverse(nextNode, current);
		

	}


}
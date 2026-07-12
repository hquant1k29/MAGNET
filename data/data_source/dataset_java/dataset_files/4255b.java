public class GPTCloneBench  {

 public Node reverse(Node previous, Node current)  {
	
    //check for null
    if (previous == null) return null;
		
    //check to see if first element
    if (previous.equals(head)) previous.setNext(null);
		
    //check to see if reached the end 
    if (current == null)  {
		
        head = previous;
			
        return head;
			
    
		}
    //Save next node
    Node temp = current.getNext();
		
    //Reverse current value
    current.setNext(previous);
		
    //Recursive call
    reverse(current, temp);
		
    return null;
		

	}


}
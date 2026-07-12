public class GPTCloneBench  {

 public Node reverse(Node prev, Node curr)  {
	
    //Base case
    if(prev == null) return null;
		
    //Check for head
    if(prev.equals(head)) prev.setNext(null);
		
    //Check for end of list
    if(curr == null)  {
		
        head = prev;
			
        return head;
			
    
		} 
    //Save next node
    Node tmp = curr.getNext();
		
    //Reverse link 
    curr.setNext(prev);
		
    //Recursive
    reverse(current, tmp);
		
    return null;
		

	}


}
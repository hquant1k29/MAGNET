public class GPTCloneBench  {

   public Node reverse (Node prev, Node curr) 
 {
	 
    if (curr == null) 
     {
		 
        head = prev;
			 
        return head;
			 
    
		} 
  
    Node nextNode = curr.getNext();
		 
    curr.setNext(prev);
		 
    prev = curr;
		 
    curr = nextNode;
		 
  
    return reverse(prev, curr);
		 

	} 


}
public class GPTCloneBench  {

 public Node reverse(Node prev, Node curr)  {
	
    //null check
    if (prev == null) return null;
		
    //check for head
    if (prev.equals(head)) prev.setNext(null);
		
    //check for end of list
    if (current == null)  {
		
        head = prev;
			
        return head;
			
   
		}
   //Save next link
   Node temp = current.getNext();
		
   //Reverse link
   current.setNext(previous);
		
   //Recursive call
   reverse(curr, temp);
		
   return null;
		

	}


}
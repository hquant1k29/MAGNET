public class GPTCloneBench  {

 Node reverseListRecursive(Node curr, Node prev)  {
	
    if (curr == null)
        return prev;
		
 
    Node nextNode = curr.next;
		
    curr.next = prev;
		
 
    return reverseListRecursive(nextNode, curr);
		

	}


}
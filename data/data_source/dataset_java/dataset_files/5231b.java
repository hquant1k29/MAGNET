public class GPTCloneBench  {

 public DListNode reverse (DListNode toBeNextNode, DListNode currentNode)  {
	
    DListNode currentHead = currentNode;
		
    if((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.next != null) currentHead = reverse(currentNode, currentNode.next);
		
    currentNode.next = toBeNextNode;
		
    return currentHead;
		

	}


}
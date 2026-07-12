public class GPTCloneBench  {

 public NestedListNode reverse (NestedListNode toBeNextNode, NestedListNode currentNode)  {
	
    NestedListNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.next != null) currentHead = reverse (currentNode, currentNode.next);
		
    currentNode.next = toBeNextNode;
		
    return currentHead;
		

	}


}
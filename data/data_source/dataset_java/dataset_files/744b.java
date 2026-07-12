public class GPTCloneBench  {

public ListNode reverse (ListNode toBeNextNode, ListNode currentNode)  {
	
    ListNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.previous != null) currentHead = reverse (currentNode, currentNode.previous);
		
    currentNode.previous = toBeNextNode;
		
    return currentHead;
		

	}


}
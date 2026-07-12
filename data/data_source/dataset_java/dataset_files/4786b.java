public class GPTCloneBench  {

public ListNode reverse (ListNode toBeNextNode, ListNode currentNode)  {
	
    ListNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.back != null) currentHead = reverse (currentNode, currentNode.back);
		
    currentNode.back = toBeNextNode;
		
    return currentHead;
		

	}


}
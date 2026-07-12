public class GPTCloneBench  {

public ListNode reverse (ListNode toBeNextNode, ListNode currentNode)  {
	
    ListNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.getNext() == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.getNext() != null) currentHead = reverse (currentNode, currentNode.getNext());
		
    currentNode.setNext(toBeNextNode);
		
    return currentHead;
		

	}


}
public class GPTCloneBench  {

 public DoublyLinkedListNode reverse(DoublyLinkedListNode toBeNextNode, DoublyLinkedListNode currentNode)  {
	
    DoublyLinkedListNode currentHead = currentNode;
		
    if((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.next != null) currentHead = reverse(currentNode, currentNode.next);
		
    currentNode.next = toBeNextNode;
		
    return currentHead;
		

	}


}
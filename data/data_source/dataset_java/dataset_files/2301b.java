public class GPTCloneBench  {

 public SinglyLinkedListNode reverse(SinglyLinkedListNode toBeNextNode, SinglyLinkedListNode currentNode)  {
	
    SinglyLinkedListNode currentHead = currentNode;
		
    if((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.next != null) currentHead = reverse(currentNode, currentNode.next);
		
    currentNode.next = toBeNextNode;
		
    return currentHead;
		

	}


}
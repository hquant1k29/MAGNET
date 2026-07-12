public class GPTCloneBench  {

 public HeaderNode reverse (HeaderNode toBeNextNode, HeaderNode currentNode)  {
	
    HeaderNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.next == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.next != null) currentHead = reverse (currentNode, currentNode.next);
		
    currentNode.next = toBeNextNode;
		
    return currentHead;
		

	}


}
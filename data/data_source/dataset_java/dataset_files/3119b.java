public class GPTCloneBench  {

 public BSTNode reverse (BSTNode toBeNextNode, BSTNode currentNode)  {
	
    BSTNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.right == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.right != null) currentHead = reverse (currentNode, currentNode.right);
		
    currentNode.right = toBeNextNode;
		
    return currentHead;
		

	}


}
public class GPTCloneBench  {

 public BinarySearchTreeNode reverse (BinarySearchTreeNode toBeNextNode, BinarySearchTreeNode currentNode)  {
	
    BinarySearchTreeNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.left == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.left != null) currentHead = reverse (currentNode, currentNode.left);
		
    currentNode.left = toBeNextNode;
		
    return currentHead;
		

	}


}
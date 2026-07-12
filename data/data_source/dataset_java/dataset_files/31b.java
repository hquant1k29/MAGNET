public class GPTCloneBench  {

 public TreeNode reverse (TreeNode toBeNextNode, TreeNode currentNode)  {
	
    TreeNode currentHead = currentNode;
		
    if ((currentNode == null || currentNode.right == null) && toBeNextNode == null) return currentHead;
		
    if (currentNode.right != null) currentHead = reverse (currentNode, currentNode.right);
		
    currentNode.right = toBeNextNode;
		
    return currentHead;
		

	}


}
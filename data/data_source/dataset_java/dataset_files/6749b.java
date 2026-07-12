public class GPTCloneBench  {

 private BSTNode mirrorView(BSTNode node)  {
	
    if (node == null || (node.left == null && node.rigth == null)) return node;
		
    BSTNode temp = node.left;
		
    node.left = node.rigth;
		
    node.rigth = temp;
		
    if (node.left != null)
        mirrorView(node.left);
		
    if (node.right != null)
        mirrorView(node.right);
		
    return node;
		

	}


}
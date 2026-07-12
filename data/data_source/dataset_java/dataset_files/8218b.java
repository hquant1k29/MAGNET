public class GPTCloneBench  {

 private BSTNode mirrorView(BSTNode node)  {
	
    if (node == null || (node.left == null && node.rigth == null)) return node;
		
    BSTNode temp = node.rigth;
		
    node.rigth = node.left;
		
    node.left = temp;
		
    if (node.rigth != null)
        mirrorView(node.rigth);
		
    if (node.left != null)
        mirrorView(node.left);
		
    return node;
		

	}


}
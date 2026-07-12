public class GPTCloneBench  {

 private BSTNode mirrorView(BSTNode node)  {
	
    if (node == null || (node.left == null && node.rigth == null)) return node;
		
    BSTNode temp = node.rigth;
		
    node.rigth = node.left;
		
    node.left = temp;
		
    mirrorView(node.left);
		
    mirrorView(node.right);
		
    return node;
		

	}


}
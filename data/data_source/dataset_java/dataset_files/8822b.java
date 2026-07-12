public class GPTCloneBench  {

//Implementation 7
private BSTNode mirrorViewSeven (BSTNode node) {
	
    if (node == null) return null;
		
    mirrorViewSeven(node.left);
		
    mirrorViewSeven(node.rigth);
		
    BSTNode temp = node.left;
		
    node.left = node.rigth;
		
    node.rigth = temp;
		
    return node;
		

	}


}
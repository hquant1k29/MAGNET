public class GPTCloneBench  {

//Implementation 8
private BSTNode mirrorViewEight (BSTNode node)  {
	
    if (node.isLeaf()) return node;
		
    BSTNode leftSubtree = mirrorViewEight(node.left);
		
    BSTNode rightSubtree = mirrorViewEight(node.rigth);
		
    node.left = rightSubtree;
		
    node.rigth = leftSubtree;
		
    return node;
		

	}


}
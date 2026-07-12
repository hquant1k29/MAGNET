public class GPTCloneBench  {

//Implementation 2
private BSTNode mirrorViewTwo (BSTNode node) {
	
    if (node == null) return node;
		
    BSTNode temp = mirrorViewTwo(node.left);
		
    node.left = mirrorViewTwo(node.rigth);
		
    node.rigth = temp;
		
    return node;
		

	}


}
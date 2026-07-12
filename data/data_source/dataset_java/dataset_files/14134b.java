public class GPTCloneBench  {

//Implementation 5
private BSTNode mirrorViewFive(BSTNode node)  {
	
    if(node==null) return node;
		
    BSTNode leftMirror = mirrorViewFive(node.left);
		
    BSTNode rightMirror = mirrorViewFive(node.rigth);
		
    node.rigth = leftMirror;
		
    node.left = rightMirror;
		
    return node;
		

	}


}
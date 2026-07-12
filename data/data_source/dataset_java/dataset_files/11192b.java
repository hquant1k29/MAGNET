public class GPTCloneBench  {

//Implementation 6
private BSTNode mirrorViewSix (BSTNode node)  {
	
    if (node != null)  {
		
        BSTNode temp = node.rigth;
			
        node.rigth = mirrorViewSix(node.left);
			
        node.left = mirrorViewSix(temp);
			
    
		}
    return node;
		

	}


}
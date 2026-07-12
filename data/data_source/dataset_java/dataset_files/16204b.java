public class GPTCloneBench  {

//Implementation 9
private BSTNode mirrorViewNine (BSTNode node)  {
	
    if (node != null)  {
		
        mirrorViewNine(node.left);
			
        mirrorViewNine(node.rigth);
			
        node.swapChildren();
			
    
		}
    return node;
		

	}


}
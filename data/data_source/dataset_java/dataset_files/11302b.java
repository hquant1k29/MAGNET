public class GPTCloneBench  {

private BSTNode mirrorViewOne (BSTNode node)  {
	
    if(node!=null) {
		
        mirrorViewOne(node.left);
			
        node.swapChildren();
			
        mirrorViewOne(node.right);
			
    
		}
    return node;
		

	}


}
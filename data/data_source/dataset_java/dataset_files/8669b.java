public class GPTCloneBench  {

//Implementation 3
private BSTNode mirrorViewThree (BSTNode node)  {
	
    if (node!=null)  {
		
        mirrorViewThree(node.rigth);
			
        mirrorViewThree(node.left);
			
        BSTNode swap = node.rigth;
			
        node.rigth = node.left;
			
        node.left = swap;
			
    
		}
    return node;
		

	}


}
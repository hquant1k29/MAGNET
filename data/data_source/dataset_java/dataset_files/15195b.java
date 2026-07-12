public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
    if (getEdges() != null)  {
		 
        getEdges().stream().filter(edge -> edge != null && edge.getNode2() == this && !edge.isPseudo())
            .findFirst().map(edge -> edge.getNode1());
			
    
		}
    return null;
		

	}


}
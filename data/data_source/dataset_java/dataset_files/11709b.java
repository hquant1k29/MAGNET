public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    return getEdges () != null && ! getEdges ().isEmpty () ? 
    getEdges().stream().filter(edge -> edge != null && edge.getNode2() == this && ! edge.isPseudo()).findFirst().orElse(null) : null;
		

	}


}
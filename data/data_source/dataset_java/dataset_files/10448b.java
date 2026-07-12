public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges() == null || getEdges().isEmpty()) return null;
		
    for (Edge edge : getEdges())  {
		
        if (edge != null && edge.getNode2() == this && ! edge.isPseudo()) return edge.getNode1();
			
    
		}
    return null;
		

	}


}
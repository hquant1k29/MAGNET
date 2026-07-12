public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if(getEdges() == null || getEdges().isEmpty()) return null;
		
    Node trueParent = null;
		
    for(Edge edge : getEdges())
        if (edge != null && edge.getNode2() == this && !edge.isPseudo())
            trueParent = edge.getNode1();
		
    return trueParent;
		

	}


}
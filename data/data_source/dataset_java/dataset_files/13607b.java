public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges() == null || getEdges().isEmpty()) return null;
		
    Iterator<Edge> edgeIterator = getEdges().iterator();
		
    while(edgeIterator.hasNext()) {
		
        Edge edge = edgeIterator.next();
			
        if(edge != null && edge.getNode2() == this && ! edge.isPseudo()) {
			
            return edge.getNode1();
				
        
			}
    
		}
    return null;
		

	}


}
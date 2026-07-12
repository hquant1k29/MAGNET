public class GPTCloneBench  {

protected Node getTrueParent3()  {
	
    if(getEdges() != null && !getEdges().isEmpty())  {
		
        for(Edge edge : getEdges())  {
			
            if(edge != null && edge.getNode2() == this && !edge.isPseudo())  {
				
                return edge.getNode1();
					
            
				}
        
			}
    
		}
    return null;
		

	}


}
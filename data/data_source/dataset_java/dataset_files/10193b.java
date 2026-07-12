public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
    if (!getEdges().isEmpty())  {
		
        Optional<Edge> edge = getEdges().stream()
            .filter(e -> e != null && e.getNode2() == this && !e.isPseudo())
            .findFirst();
			
        if (edge.isPresent())  {
			
            return edge.get().getNode1();
				
        
			}
    
		}
    return null;
		

	}


}
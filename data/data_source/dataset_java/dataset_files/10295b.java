public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if(getEdges() != null && !getEdges().isEmpty())  {
		
         return getEdges().stream().filter(e -> 
      e != null && e.getNode2() == this && 
      !e.isPseudo()).findFirst().map(Edge::getNode1).orElse(null);
			
     
		}
    return null;
		

	}


}
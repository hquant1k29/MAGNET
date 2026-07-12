public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges() == null || getEdges().isEmpty()) return null;
		
    Optional<Edge> edge = getEdges().stream().filter(e -> e != null && e.getNode2() == this && !e.isPseudo()).findFirst();
		
    return edge.isPresent() ? edge.get().getNode1() : null;
		

	}


}
public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges().isEmpty()) return null;
		
    return getEdges().stream().filter(e -> e != null).filter(e -> e.getNode2() == this && !e.isPseudo()).map(Edge::getNode1).findFirst().orElse(null);
		

	}


}
public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges()!= null && !getEdges().isEmpty())  {
		
        List<Edge> filteredEdges =   getEdges().stream().filter(e -> e != null && e.getNode2() == this && !e.isPseudo()).collect(Collectors.toList());
			
        if(!filteredEdges.isEmpty()) return filteredEdges.get(0).getNode1();
			
    
		}
    return null;
		

	}


}
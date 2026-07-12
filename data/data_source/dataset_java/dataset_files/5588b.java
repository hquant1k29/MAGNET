public class GPTCloneBench  {

protected Node getTrueParent ()  {
	
    if (getEdges () == null || getEdges ().isEmpty ())  {
		
        return null;
			
    
		}    for (Edge e : getEdges ())  {
		
        if (e != null && e.getNode2 () == this && ! e.isPseudo ())  {
			
            return e.getNode1 ();
				
        
			}
    
		}    return null;
		

	}


}
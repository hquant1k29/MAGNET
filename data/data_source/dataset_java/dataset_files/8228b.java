public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
    if (!getEdges().isEmpty())  {
		
        for (int i = 0;
			 i < getEdges().size();
			 i++) {
			
            Edge e = getEdges().get(i);
				
            if (e != null && e.getNode2() == this && !e.isPseudo())  {
				
                return e.getNode1();
					
            
				}
        
			}
    
		}
    return null;
		

	}


}
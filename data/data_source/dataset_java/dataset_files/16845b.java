public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
    if(getEdges() != null)  {
		
        getEdges().stream().filter(e ->  {
			
            if(e != null && e.getNode2() == this && !e.isPseudo())  {
				
                return true;
					
            
				}
            return false;
				
        
			}).forEach(e ->  {
			
            return e.getNode1();
				
        
			});
			   
    
		}
    return null;
		

	}


}
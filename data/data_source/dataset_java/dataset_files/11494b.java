public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
    if (ListUtils.isNotEmpty(getEdges()))   {
		
        List<Edge> edges = getEdges();
			
        for (int i = 0;
			 i < edges.size();
			 i++)  {
			
            if (edges.get(i) != null && edges.get(i).getNode2() == this && !edges.get(i).isPseudo())  {
				
                return edges.get(i).getNode1();
					
            
				}
        
			}
    
		}
    return null;
		

	}


}
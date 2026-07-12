public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
   Iterator<Edge> edgeIterator = getEdges().iterator();
		
   while(edgeIterator.hasNext())  {
		
      Edge e = edgeIterator.next();
			
      if(e != null && e.getNode2() == this && !e.isPseudo())  {
			
        return e.getNode1();
				
      
			}
   
		}
   return null;
		

	}


}
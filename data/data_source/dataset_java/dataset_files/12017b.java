public class GPTCloneBench  {

 protected Node getTrueParent()  {
	
   int edgesSize = getEdges().size();
		
   if (edgesSize > 0)  {
		
     for (int i = 0;
			 i < edgesSize;
			 i++)  {
			
       Edge edge = getEdges().get(i);
				
       if (edge != null && edge.getNode2() == this && !edge.isPseudo())  {
				
         return edge.getNode1();
					
       
				}
     
			}
   
		}
   return null;
		

	}


}
public class GPTCloneBench  {

 protected Node getTrueParent()  {
	 
   for (Edge e : getEdges())  {
		 
     if (e != null && e instanceof Edge && ((Edge)e).getNode2() == this && !e.isPseudo())  {
			 
       return e.getNode1();
				 
     
			} 
   
		} 
   return null;
		 

	}


}
public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
	  int result = -1;
		
	  Set < Integer > leaves = new TreeSet < > (Collections.reverseOrder());
		
	  for (int i = A.length -1;
		 i >= 0;
		 i --)  {
		
	      leaves.add (A [i]);
			
	      if (leaves.contains (X) && leaves.size () == X) result = A.length -i -1;
			 
	  
		}
	  return result;
		

	}


}
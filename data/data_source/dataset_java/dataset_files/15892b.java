public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
	  int result = -1;
		
	  Set < Integer > leaves = new LinkedHashSet < > (Collections.reverseOrder());
		
	  for (int i = 0;
		 i < A.length;
		 i ++)  {
		
	      leaves.add (A [i]);
			
	      if (leaves.contains (X) && leaves.size () == X) result = A.length -i -1;
			
	  
		}
	  return result;
		

	}


}
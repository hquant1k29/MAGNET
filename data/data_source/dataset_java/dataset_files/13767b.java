public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
   int leavesGathered = 0;
		
   boolean[] hasLeaf = new boolean[X+1];
		
   
   for (int i = 0;
		 i < A.length;
		 i++)  {
		
       if (!hasLeaf[A[i]])  {
			
           leavesGathered++;
				
           hasLeaf[A[i]] = true;
				
           if (leavesGathered == X) return i;
				
       
			}
   
		} 
   return -1;
		

	}


}
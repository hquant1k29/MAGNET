public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
   boolean[] isLeaf = new boolean[X];
		 
   int count = 0;
		 
   for (int i = 0;
		
   i < A.length;
		 i ++)  {
		 
      if (A [i] <= X && !isLeaf [A [i] - 1])  {
			 
         isLeaf [A [i] - 1] = true;
				 
         count ++;
				 
         if (count == X) return i;
				
      
			} 
   
		}
   return -1;
		 

	}


}
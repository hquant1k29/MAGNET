public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
   int[] leaves = new int[X];
		 
   int count = 0;
		 
   for (int i = 0;
		 
   i < A.length;
		 i ++)  {
		 
      if (A [i] <= X && leaves [A [i] - 1] == 0)  {
			 
         leaves [A [i] - 1] ++;
				 
         count ++;
				 
      
			} 
      if (count == X) return i;
			 
   
		} 
   return -1;
		 

	}


}
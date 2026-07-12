public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	 
   for (int i = 0;
		
   i < A.length;
		 i ++)  {
		 
      if (A [i] == X)  {
			 
         for (int j = 0;
				 j < i;
				 j ++)  {
				 
            if (A [j] == X) return j;
					 
         
				} 
      
			} 
   
		} 
   return -1;
		 

	}


}
public class GPTCloneBench  {

 
public int solution (final int X, final int [] A)  {
	
     int missing = X * (X + 1) / 2;
		
     for (int i = 0;
		 i < A.length;
		 i++)  {
		
         if (A[i] <= X)
             missing -= A[i];
			
         if (missing == 0)
             return i;
			
     
		}
     return -1;
		

	}


}
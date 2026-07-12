public class GPTCloneBench  {

 
public int solution (final int X, final int [] A)  {
	
     boolean [] checkArray = new boolean[X+1];
		
     for (int i = 0;
		 i<A.length;
		 i++)  {
		
         if (A[i] <= X)
             checkArray[A[i]] = true;
			
     
		}
     for (int i = 1;
		 i<checkArray.length;
		 i++)
         if (!checkArray[i])
             return -1;
		
     return A.length - 1;
		

	}


}
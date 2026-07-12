public class GPTCloneBench  {

  public int solution(final int X, final int [] A)  {
	
      boolean[] emptyPosition = new boolean[X + 1];
		
      for (int i = 0;
		 i < A.length;
		 i++)  {
		
          emptyPosition[A[i]] = true;
			
          int j;
			
          for (j = 1;
			 j <= X;
			 j++)  {
			
              if (!emptyPosition[j])  {
				
                 break;
					
              
				}
          
			}
          if (j == X+1)  {
			
              return i;
				
          
			}
      
		}
      return -1;
		

	}


}
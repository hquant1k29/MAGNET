public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int time = -1;
		
    boolean [] check = new boolean[X+1];
		
    Arrays.fill(check, Boolean.FALSE);
		
    for (int x = 0;
		 x < A.length;
		 x++)  {
		
        if (A[x] <= X && !check[A[x]])  {
			
            check[A[x]] = true;
				
        
			}
        if (!Arrays.asList(check).contains(false))  {
			
            time = x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
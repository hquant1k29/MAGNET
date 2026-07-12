public class GPTCloneBench  {

 int solution (int X, int [] A)  {
	
    boolean [] check = new boolean [X];
		
    int cmp = 0;
		
    int time = - 1;
		
    for (int x = 0;
		 x < A.length;
		 x ++)  {
		
        int temp = A[x];
			
        if(temp <= X && !check[temp - 1])  {
			
            check[temp - 1] = true;
				
            cmp ++;
				
            if (cmp == X)  {
				
                time = x;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}
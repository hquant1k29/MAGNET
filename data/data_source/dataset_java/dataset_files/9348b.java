public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int ans = -1;
		 
    int [] indices = new int [X + 1];
		
    int numberOfXs = 0;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (indices [A [i]] == 0)  {
			
            indices [A [i]] = 1;
				
            numberOfXs += 1;
				
            if (numberOfXs == X)  {
				
                ans = i;
					
                break;
					
            
				}
        
			}
    
		}
    return ans;
		

	}


}
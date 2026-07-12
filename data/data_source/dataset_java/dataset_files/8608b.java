public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int [] indices = new int [X + 1];
		
    int number = 0;
		
    int ans = -1;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (indices [A [i]] == 0)  {
			
            indices [A [i]] = A [i];
				
            number += 1;
				
            if (number == X)  {
				
                ans = i;
					
                break;
					
            
				}
        
			}
    
		}
    return ans;
		

	}


}
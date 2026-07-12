public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    for (int i = 0;
		
    i < M;
		 i ++)  {
		
        int startIndex = P [i];
			
        int endIndex = Q [i];
			
        int minimum = 4;
			
        for (int j = startIndex;
			 j <= endIndex;
			 j++)  {
			
            char c = S.charAt(j);
				
            if (c == 'A')  {
				
                minimum = 1;
					
                break;
					
            
				} else if (c == 'C')  {
				
                minimum = 2;
					
                break;
					
            
				} else if (c == 'G')  {
				
                minimum = 3;
					
                break;
					
            
				}
        
			}
        result [i] = minimum;
			
    
		}
    return result;
		

	}


}
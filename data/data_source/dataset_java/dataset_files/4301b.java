public class GPTCloneBench  {

public int solution (int K, int [] C)  {
	
    int size = C.length;
		
    int [] check = new int [K];
		
    int cmp = 0;
		
    int time = - 1;
		
    for (int x = 0;
		
    x < size;
		 x ++)  {
		
        int temp = C [x];
			
        if (temp <= K)  {
			
            if (check [temp - 1] > 0)  {
				
                continue;
					
            
				}
            check [temp - 1] ++;
				
            cmp ++;
				
        
			}
        if (cmp == K)  {
			
            time = x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int size = A.length;
		
    int [] check = new int [X];
		
    int cmp = 0;
		
    int time = - 1;
		
    int x = 0;
		
    while(x < size)  {
		
        int temp = A [x];
			
        if (temp <= X)  {
			
            if (check [temp - 1] == 0)  {
				
                check [temp - 1] ++;
					
                cmp ++;
					
            
				}
        
			}
        if (cmp == X)  {
			
            time = x;
				
            break;
				
        
			}
        x++;
			
    
		}
    return time;
		

	}


}
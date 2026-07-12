public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int size = A.length;
		
    int [] check = new int [X];
		
    int cmp = 0;
		
    for (int x = 0;
		 x < size;
		 x ++)  {
		
        int temp = A [x];
			
        if (temp <= X && check [temp - 1]++ == 0)  {
			
            cmp ++;
				
            if (cmp == X)  {
				
				break;
					
					
            
				}
        
			}
    
		}
    if(cmp == X)
        return x;
		
    else
        return -1;
		

	}


}
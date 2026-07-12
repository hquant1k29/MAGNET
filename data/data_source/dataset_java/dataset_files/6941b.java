public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int size = A.length;
		
    boolean [] check = new boolean [X + 1];
		
    int cmp = 0;
		
    int time = - 1;
		
    for (int x = 0;
		
    x < size;
		 x ++)  {
		
        int temp = A [x];
			
        if (temp <= X && !check [temp])  {
			
            check [temp] = true;
				
            cmp ++;
				
        
			}
        if (cmp == X)  {
			
            time = x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
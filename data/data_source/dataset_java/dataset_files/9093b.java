public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int size = A.length;
		
    int cmp = 0;
		
    int time = -1;
		
    int[] check = new int[X+1];
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        if (A[x] <= X && check[A[x]] == 0)  {
			
            check[A[x]]++;
				
            cmp++;
				
        
			}
        if (cmp == X)  {
			
            time = x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
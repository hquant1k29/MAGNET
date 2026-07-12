public class GPTCloneBench  {

  int solution(int X, int[] A)  {
	
    int size = A.length;
		
    boolean[] check = new boolean[X];
		
    int cmp = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        if (A[x] <= X && check[A[x]-1] == false)  {
			
            check[A[x]-1] = true;
				
            cmp++;
				
            if (cmp == X)  {
				
                time = x;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}
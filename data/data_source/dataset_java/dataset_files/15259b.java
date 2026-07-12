public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int time = -1, count = 0;
		
    int[] check = new int[X + 1];
		
    for (int x = 0;
		 x < A.length;
		 x++)  {
		
        if (A[x] <= X)  {
			
            if (check[A[x]] == 0)  {
				
                check[A[x]]++;
					
                count++;
					
            
				}
        
			}
        if (count == X)  {
			
            time = x;
				
            break;
				
        
			}
    
		}
    return time;
		

	}


}
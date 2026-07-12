public class GPTCloneBench  {

 
public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    boolean[] check = new boolean[X];
		
    int cmp = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        int temp = A[x];
			
        if (temp <= X && !check[temp - 1])  {
			
            check[temp - 1] = true;
				
            cmp += 1;
				
            if (cmp == X)  {
				
                time = x;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}
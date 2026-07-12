public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    int cmp = 0;
		
    boolean[] check = new boolean[X];
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        int temp = A[x];
			
        if (temp <= X && !check[temp - 1])  {
			
            check[temp - 1] = true;
				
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
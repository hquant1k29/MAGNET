public class GPTCloneBench  {

 
public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    int[] check = new int[X + 1];
		
    int count = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        int temp = A[x];
			
        if (temp <= X && check[temp] == 0)  {
			
            check[temp] += 1;
				
            count += 1;
				
            if (count == X)  {
				
                time = x;
					
                break;
					
            
				}
        
			}
    
		}
    return time;
		

	}


}
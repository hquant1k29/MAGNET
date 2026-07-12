public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int size = A.length;
		
    int[] check = new int [X];
		
    int count = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < size;
		 x++)  {
		
        int element = A[x];
			
        if (element < X)  {
			
            if (check[element] == 0)  {
				
                check[element] = 1;
					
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
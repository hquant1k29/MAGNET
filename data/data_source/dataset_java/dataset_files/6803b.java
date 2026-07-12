public class GPTCloneBench  {

 
public int solution(int X, int[] A)  {
	
    Set<Integer> check = new HashSet<Integer>();
		
    int cmp = 0;
		
    int time = -1;
		
    for (int x = 0;
		 x < A.length;
		 x++)  {
		
        int temp = A[x];
			
        if (temp <= X)  {
			
            if (check.contains(temp))  {
				
                continue;
					
            
				}
            check.add(temp);
				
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
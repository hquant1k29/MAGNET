public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int index = 0;
		
    int total = (X * (X + 1)) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    for (int val : A)  {
		
        if (val <= X)  {
			
            total -= val;
				
            if (total == 0 && set.add(val))  {
				
                return index;
					
            
				}
        
			}
        index++;
			
    
		}
    return -1;
		

	}


}
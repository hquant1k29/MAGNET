public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Map<Integer, Integer> checkStatus = new HashMap<>();
		
    int cover = 0;
		
    for(int idx=0;
		idx<A.length;
		idx++)  {
		
        int val = A[idx];
			
        if(val <= X && !checkStatus.containsKey(val))  {
			
            checkStatus.put(val, idx);
				
            cover++;
				
            if(cover == X)  {
				
                return idx;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    Map<Integer,Integer> map=new HashMap<>();
		
    int jump=0;
		
    for(int i=0;
		i<A.length;
		i++) {
		
        if(map.get(A[i])==null && A[i]<=X) {
			
            map.put(A[i],A[i]);
				
            jump++;
				
            if(jump==X)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}
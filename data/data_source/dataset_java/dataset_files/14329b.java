public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    Map<Integer, Integer> map = new HashMap<>();
		
    for(int index = A.length - 1;
		 index >= 0;
		 index--)  {
		
        map.put(A[index], index);
			
    
		}
    int earliestTime = -1;
		
    for(int i = 1;
		 i < X +1;
		 i++)  {
		
        Integer time = map.get(i);
			
        if(time != null && time > earliestTime) earliestTime = time;
			
        if(time == null) return -1;
			
    
		}
    return earliestTime;
		

	}


}
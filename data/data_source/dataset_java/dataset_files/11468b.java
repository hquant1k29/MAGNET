public class GPTCloneBench  {

public int solution(int X, int[] A )  {
	
    Set<Integer> stepsSet = new HashSet<>(X);
		
    int destination = (1 + X) * X / 2;
		    for (int time = 0;
		 time < A.length;
		 time++)  {
		
        stepsSet.add(A[time]);
			
        destination -= A[time];
			
        if (destination == 0 && stepsSet.size() == X) 
            return time;
			
    
		}
    return -1;
		

	}


}
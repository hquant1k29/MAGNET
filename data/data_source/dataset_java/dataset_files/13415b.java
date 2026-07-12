public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum = (X * (X + 1)) / 2;
		
    Set<Integer> set = new HashSet<>();
		
    int current = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.contains(A[i]))  {
			
            total += A[i];
				
            set.add(A[i]);
				
        
			}
        if (sum == current) return i;
			
    
		}
    return -1;
		

	}


}
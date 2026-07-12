public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int total = (X * (X + 1)) / 2;
		
    HashSet<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!set.contains(A[i]))  {
			
            set.add(A[i]);
				
            total = total - A[i];
				
            if (total == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int sum1 = X * (X + 1) / 2, sum2 = 0;
		
    HashSet<Integer> set = new HashSet<Integer>();
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if(!set.contains(A[i]))  {
			
            set.add(A[i]);
				
            sum2 += A[i];
				
            if (sum2 == sum1) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
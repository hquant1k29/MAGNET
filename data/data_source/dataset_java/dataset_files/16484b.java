public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    Set<Integer> set = Stream.of(A)
                          .mapToInt(i -> i)
                          .boxed()
                          .collect(Collectors.toSet());
		
    int sum1 = Arrays.stream(A).sum();
		
    int sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (set.remove(A[i]))  {
			
            sum2 += A[i];
				
            if (sum1 == sum2) return i;
				
        
			}
    
		}
    return - 1;
		

	}


}
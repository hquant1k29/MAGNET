public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    List<Integer> emptyPosition = IntStream.rangeClosed(1, X).boxed().collect(Collectors.toCollection(ArrayList::new));
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        emptyPosition.remove(Integer.valueOf(A[i]));
			
        if (emptyPosition.isEmpty())  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public int solution(int [] A)  {
	
    List<Integer> list = Arrays.stream(A).boxed().collect(Collectors.toList());
		
    for (Integer i: list)  {
		
        if (Collections.frequency(list, i)>1 || i>A.length)  {
			
            return NOT_PERMUTATION;
				
        
			}
    
		}
    return PERMUTATION;
		

	}


}
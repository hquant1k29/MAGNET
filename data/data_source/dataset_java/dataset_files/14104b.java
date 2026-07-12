public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    return new TreeSet<Integer>()  {
		 {
			
        addAll(Arrays.stream(A).boxed().collect(Collectors.toList()));
				
    
			}
		}.stream().reduce(Integer::sum).orElse(-1);
		

	}


}
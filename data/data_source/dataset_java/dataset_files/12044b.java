public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    List <Integer> positions = IntStream.range(1, X+1).boxed().collect(Collectors.toList());
		
    int indexCount = 0;
		
    for(int leaf : A) {
		
        positions.remove((Integer) leaf);
			
        if(positions.isEmpty()) {
			
            return indexCount;
				
        
			}
        indexCount++;
			
    
		}
    return -1;
		

	}


}
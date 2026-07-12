public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    Set<Integer> leaves = new TreeSet<>();
		
    for (int element : A)  {
		
        leaves.add(element);
			
        if (leaves.size() == X && leaves.contains(X)) 
            return element;
			
    
		}
    return -1;
		

	}


}
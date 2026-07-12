public class GPTCloneBench  {

public int solution(int X, int [] A)  {
	
    Set<Integer> set = new TreeSet<>();
		
    for (int i : A)  {
		
        if (i <= X) set.add(i);
			
        if (set.size() == X) return i;
			
    
		}
    return -1;
		

	}


}
public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int i = -1;
		
    HashSet<Integer> distinct = new HashSet<>();
		
    while (++i < A.length)  {
		
        if (A[i] <= X && distinct.add(A[i]) && X == distinct.size())  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}
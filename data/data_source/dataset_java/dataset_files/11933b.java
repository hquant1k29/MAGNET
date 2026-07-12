public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    HashSet<Integer> leaves = new HashSet<>();
		
    int size = 0;
		
    while (size < A.length)  {
		
        if(leaves.add(A[size]) && leaves.size()==X)
        return size;
			
        size++;
			
    
		}
    return -1;
		

	}


}
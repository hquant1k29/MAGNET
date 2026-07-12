public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] trees = new boolean[X];
		
    int treesCount = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)
        if (A[i] <= X && !trees[A[i] - 1])  {
		
            trees[A[i] - 1] = true;
			
            if (++treesCount == X)
                return i;
			
        
		}
    return -1;
		

	}


}
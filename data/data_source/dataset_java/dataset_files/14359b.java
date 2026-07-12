public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] leaves = new boolean[X+1];
		
    int expectedSum = X*(X+1)/2;
		
    int actualSum = 0;
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        int position = A[i];
			
        if (position <= X && !leaves[position])  {
			
            leaves[position] = true;
				
            actualSum += position;
				
            if (expectedSum == actualSum) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
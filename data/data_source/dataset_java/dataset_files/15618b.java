public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] count = new int[X + 1];
		
    int remaining = X;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        int num = A[i];
			
        if (count[num] == 0)  {
			
            if (num <= X) remaining--;
				
            count[num]++;
				
            if (remaining == 0) return i;
				
        
			}
    
		}
    return -1;
		

	}


}
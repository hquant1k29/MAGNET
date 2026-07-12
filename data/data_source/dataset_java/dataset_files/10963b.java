public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] accessed = new int[X + 1];
		
    int totalSum = (X * (X + 1)) / 2;
		
    int sum = 0;
		
    for (int index = 0;
		 index < A.length;
		 index++)  {
		
        if (A[index] <= X && accessed[A[index]] == 0)  {
			
            accessed[A[index]] = 1;
				
            sum += A[index];
				
            if (sum == totalSum)
                return index;
				
        
			}
    
		}
    return -1;
		

	}


}
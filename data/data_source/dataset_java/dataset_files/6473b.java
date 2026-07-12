public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] tempArray = new int[X];
		
    int count = 0;
		
    int index = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && tempArray[A[i] - 1] == 0)  {
			
            tempArray[A[i] - 1] = A[i];
				
            count++;
				
        
			}
        if (count == X)  {
			
            index = i;
				
            break;
				
        
			}
    
		}
    return index;
		

	}


}
public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int index = -1;
		
    int[] count = new int[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && count[A[i]]++ == 0)  {
			
            X -= 1;
				
            if (X == 0)  {
				
                index = i;
					
                break;
					
            
				}
        
			}
    
		}
    return index;
		

	}


}
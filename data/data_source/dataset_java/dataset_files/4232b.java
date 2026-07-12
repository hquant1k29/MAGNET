public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int size = A.length;
		
    int[] foundValues = new int[X];
		
    int counter = 0;
		
    int result = -1;
		 
    
    for (int i = 0;
		 i < size;
		 i++)  {
		
        int num = A[i];
			 
        if (num <= X && foundValues[num - 1] == 0)  {
			 
            foundValues[num - 1]++;
				 
            counter++;
				 
        
			} 
        if (counter == X)  {
			 
            result = i;
				
            break;
				
        
			}
    
		}
    return result;
		

	}


}
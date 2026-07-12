public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int list[] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
 
    boolean[] isFound = new boolean[X];
		
    int totalFound = 0;
		
     
    for (int i = 0;
		 i < list.length;
		 i++)  {
		
        if (!isFound[list[i] - 1])  {
			
            isFound[list[i] - 1] = true;
				
            totalFound++;
				
            sum += list[i];
				
            if (sum == sumV)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
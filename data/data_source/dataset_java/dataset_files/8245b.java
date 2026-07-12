public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int list[] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    
    int n = 0;
		
    while(n < list.length)  {
		
        if (list[n] <= searchedValue)  {
			
            sum += list[n];
				
            if(sum == sumV)  {
				
                return n;
					
            
				}
        
			}
        ++n;
			
    
		}
    return -1;
		

	}


}
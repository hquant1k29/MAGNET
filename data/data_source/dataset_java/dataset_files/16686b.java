public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int sum = 0;
		
    int searchedValue = X;
		
    for(int i = 0;
		 i <= searchedValue;
		 i++)  {
		
        boolean found = false;
			
        for(int a : A)  {
			
            if (i == a)  {
				
                found = true;
					
                break;
					
            
				}
        
			}  
        if (found)  {
			
            sum += i;
				   
        
			}
    
		}
    if (sum == searchedValue * (searchedValue + 1) / 2)  {
		
        for(int iii = 0;
			 iii < A.length;
			 iii++)  {
			
            if(A[iii] == searchedValue)  {
				
                return iii;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}
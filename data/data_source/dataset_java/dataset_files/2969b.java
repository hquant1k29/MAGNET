public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int list [] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    boolean [] arrayChecked = new boolean [A.length];
		
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		
        if (list [iii] <= searchedValue && ! arrayChecked [iii])  {
			
            sum += list [iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            arrayChecked [iii] = true;
				
        
			}
    
		}
    return - 1;
		

	}


}
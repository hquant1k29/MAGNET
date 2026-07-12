public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int list [] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    Set<Integer> usedValues = new HashSet<>();
		
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		
        int value = list[iii];
			
        if (list [iii] <= searchedValue && usedValues.contains(value))  {
			
            sum += list [iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            usedValues.add (list [iii]);
				
        
			}
    
		}
    return - 1;
		

	}


}
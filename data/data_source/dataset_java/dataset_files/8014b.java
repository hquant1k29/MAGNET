public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int list [] = A;
		     
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    int sum = 0;
		
    Set<Integer> checkedValues = new LinkedHashSet<>();
		
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		
        int value = list [iii];
			
        if (list [iii] <= searchedValue && !checkedValues.contains (value))  {
			
            sum += list [iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            checkedValues.add (value);
				
        
			}
    
		}
    return - 1;
		

	}


}
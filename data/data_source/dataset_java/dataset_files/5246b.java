public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int list [] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    Set < Integer > valuesUsed = new HashSet < Integer > ();
		
    for (int iii = 0;
		
    iii < list.length;
		 iii ++)  {
		
        if (list [iii] <= searchedValue && ! valuesUsed.contains (list [iii]))  {
			
            sum += list [iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            valuesUsed.add (list [iii]);
				
        
			}
    
		}
    return - 1;
		

	}


}
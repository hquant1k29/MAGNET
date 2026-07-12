public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
        int list [] = A;
		
        int sum = 0;
		
        int searchedValue = X;
		
        int sumV = searchedValue * (searchedValue + 1) / 2;
		
        NavigableSet <Integer> navigableSet = new TreeSet < Integer > ();
		
        for (int iii = 0;
		 iii < list.length;
		 iii++)  {
		
            if (list[iii] <= searchedValue && !navigableSet.contains(list[iii]))  {
			
                sum += list[iii];
				
                if (sum == sumV)  {
				
                    return iii;
					
                
				}
                navigableSet.add(list[iii]);
				
            
			}
        
		}
        return -1;
		

	}


}
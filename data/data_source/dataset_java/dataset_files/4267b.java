public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
        int list [] = A;
		
        int sum = 0;
		
        int searchedValue = X;
		
        int sumV = searchedValue * (searchedValue + 1) / 2;
		
        Set < Integer > hashSet = new HashSet < Integer > ();
		
        for (int index = 0;
		 index < list.length;
		 index++)  {
		
            if (list[index] <= searchedValue && !hashSet.contains(list[index]))  {
			
                sum += list[index];
				
                if (sum == sumV)  {
				
                    return index;
					
                
				}
                hashSet.add(list[index]);
				
            
			}
        
		}
        return -1;
		

	}


}
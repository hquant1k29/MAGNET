public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
        int list[] = A;
		
        int sum = 0;
		
        int searchedValue = X;
		
        int sumV = searchedValue * (searchedValue + 1) / 2;
		
        Collection<Integer> listSet = new ArrayList<Integer>();
		
        for (int iii = 0;
		 iii < list.length;
		 iii++)  {
		
            if (list[iii] <= searchedValue && !listSet.contains(list[iii]))  {
			
                sum += list[iii];
				
                if (sum == sumV)  {
				
                    return iii;
					
                
				}
                listSet.add(list[iii]);
				
            
			}
        
		}
        return -1;
		

	}


}
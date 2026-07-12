public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int[] list = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    List<Integer> arrayList = new ArrayList<Integer>();
		
    for (int i = 0;
		 i < list.length;
		 i++)  {
		
        if (list[i] <= searchedValue && !arrayList.contains(list[i]))  {
			
            sum += list[i];
				
            if (sum == sumV)  {
				
                return i;
					
            
				}
            arrayList.add(list[i]);
				
        
			}
    
		}
    return -1;
		

	}


}
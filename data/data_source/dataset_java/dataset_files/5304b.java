public class GPTCloneBench  {

public int solution (int X, int [] A)  {
	
    int list[] = A;
		
    int sum = 0;
		
    int searchedValue = X;
		
    int sumV = searchedValue * (searchedValue + 1) / 2;
		
    int[] marksArray = new int[A.length];
		
    for (int iii = 0;
		 iii < list.length;
		 iii++)  {
		
        if (list[iii] <= searchedValue && marksArray[iii] == 0)  {
			
            sum += list[iii];
				
            if (sum == sumV)  {
				
                return iii;
					
            
				}
            marksArray[iii] = 1;
				
        
			}
    
		}
    return -1;
		

	}


}
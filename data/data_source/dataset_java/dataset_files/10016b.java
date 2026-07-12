public class GPTCloneBench  {

public void sort(int[] input)  {
	
    for (int i = 0;
		 i < input.length;
		 i++)  {
		
        int min = input[i];
			
        int minId = i;
			
        for (int j = i+1;
			 j < input.length;
			 j++)  {
			
            if (input[j] < min)  {
				
                min = input[j];
					
                minId = j;
					
            
				}
        
			}
        // swapping
        int temp = input[i];
			
        input[i] = min;
			
        input[minId] = temp;
			
    
		}

	}


}
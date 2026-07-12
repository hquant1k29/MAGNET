public class GPTCloneBench  {

public static void bubbleSort (int [] numArray)  {
	
    for (int i = 0;
		 i < numArray.length - 1;
		 i++)  {
		
        for (int j = 0;
			 j < numArray.length - 1 - i;
			 j++)  {
			
            if (numArray[j] > numArray[j + 1])  {
				
                int temp = numArray[j];
					
                numArray[j] = numArray[j + 1];
					
                numArray[j + 1] = temp;
					
            
				}
        
			}
    
		}

	}


}
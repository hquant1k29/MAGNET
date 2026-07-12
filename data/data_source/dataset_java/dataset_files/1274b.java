public class GPTCloneBench  {

 public static void bubbleSort(int [] numArray)  {
	
    int n = numArray.length;
		
    int temp = 0;
		
    for (int i = n-1;
		 i > 0;
		 i--)  {
		
        for (int j = i;
			 j > 0;
			 j--)  {
			  
            if (numArray[j - 1] > numArray[j])  {
				
                temp = numArray[j - 1];
					
                numArray[j - 1] = numArray[j];
					
                numArray[j] = temp;
					
            
				}
        
			}
    
		}

	}


}
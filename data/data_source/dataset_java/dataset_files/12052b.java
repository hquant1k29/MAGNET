public class GPTCloneBench  {

  public static void bubbleSort(int [] numArray)  {
	 
    int n = numArray.length;
		 
    int temp = 0;
		 
    for (int i = n-1;
		 i > 0;
		 i--)  {
		 
        for (int j = 0;
			 j < i;
			 j++)  {
			  
            if (numArray[j] > numArray[j+1])  {
				 
                temp = numArray[j];
					 
                numArray[j] = numArray[j+1];
					 
                numArray[j+1] = temp;
					 
            
				} 
        
			} 
    
		}

	}


}
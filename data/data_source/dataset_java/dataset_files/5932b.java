public class GPTCloneBench  {

public static int findArray (int [] array, int [] subArray)  {
	
    int index = - 1;
		
arrayLoop : for (int i = 0;
		
    i < array.length;
		 i ++)  {
		        int j;
			
        for (j = 0;
			 j < subArray.length;
			 j ++)  {
			
            if (i + j > array.length - 1 || array [i + j] != subArray [j]) continue arrayLoop;
				
        
			}
        if (j == subArray.length)  {
			
            index = i;
				 
        
			}
    
		}
    return index;
		

	}


}
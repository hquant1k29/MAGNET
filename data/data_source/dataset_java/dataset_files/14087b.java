public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    for (int i = 0;
		 i <= array.length - subArray.length;
		 i++)  {
		
        int j;
			
        for (j = 0;
			 j < subArray.length;
			 j++)
            if (array[i + j] != subArray[j]) break;
			
        if (j == subArray.length) return i;
			
    
		}
    return -1;
		

	}


}
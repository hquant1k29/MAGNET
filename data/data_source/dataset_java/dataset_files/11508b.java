public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    int subArrayLength = subArray.length;
		
    int limit = array.length - subArrayLength;
		
    for (int i = 0;
		 i <= limit;
		 i++) 
        if (Arrays.equals(subArray, Arrays.copyOfRange(array, i, i + subArrayLength))) return i;
		
    return -1;
		

	}


}
public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	   
    int[] newArray = Arrays.copyOfRange(array, 0, array.length-subArray.length+1);
		
    for (int i = 0;
		 i < newArray.length;
		 i++)  {
		
        if (Arrays.equals(Arrays.copyOfRange(array, i, i + subArray.length), subArray))  return i;
			
    
		}
    return -1;
		

	}


}
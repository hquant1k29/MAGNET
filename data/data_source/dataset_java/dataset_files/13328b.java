public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    for (int i = 0;
		 i <= array.length - subArray.length;
		 i++)
        if (Arrays.equals(Arrays.copyOfRange(array, i, i+subArray.length), subArray)) return i;
		
    return -1;
		

	}


}
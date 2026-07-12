public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    String arrayString = Arrays.toString(array);
		
    String subArrayString = Arrays.toString(subArray);
		
    return arrayString.indexOf(subArrayString);
		

	}


}
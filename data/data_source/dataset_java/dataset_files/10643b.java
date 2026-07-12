public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    return Arrays.toString(array).indexOf(Arrays.toString(subArray).replace(",","").replace(" ","").replace("[","").replace("]",""));
		

	}


}
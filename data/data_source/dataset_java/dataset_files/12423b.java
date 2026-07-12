public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    if(subArray.length > array.length) return -1;
		
    String arr = Arrays.toString(array).replace(",","");
		
    String subArr = Arrays.toString(subArray).replace(",","");
		
    return arr.indexOf(subArr);
		

	}


}
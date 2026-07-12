public class GPTCloneBench  {

public static int findArray(int[] array, int[] subArray)  {
	
    StringBuilder sb = new StringBuilder();
		
    for(int num : array) sb.append(num + ",");
		
    return sb.toString().indexOf(Arrays.toString(subArray).replaceAll("\\[|\\]|\\s", ""));
		

	}


}
public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j - i + 1][];
		
    for (int k = i;
		 k <= j;
		 k++)
        result[k - i] = array[k];
		
    return result;
		

	}


}
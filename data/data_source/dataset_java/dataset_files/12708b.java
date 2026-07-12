public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j - i + 1][];
		
    for (int k = 0;
		 i <= j;
		 i++, k++)
        result[k] = array[i];
		
    return result;
		

	}


}
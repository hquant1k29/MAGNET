public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j - i + 1][];
		
    System.arraycopy(array, i, result, 0, j - i + 1);
		
    return result;
		

	}


}
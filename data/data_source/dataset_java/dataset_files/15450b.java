public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j-i+1][];
		
    java.util.List<int[]> list = java.util.Arrays.asList(array).subList(i, j+1);
		
    return list.toArray(result);
		

	}


}
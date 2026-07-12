public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j-i+1][];
		
    java.util.Deque<int[]> deque = new java.util.ArrayDeque<>();
		
    while (i <= j)
        deque.add(array[i++]);
		
    return deque.toArray(result);
		

	}


}
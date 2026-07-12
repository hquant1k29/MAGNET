public class GPTCloneBench  {

 public static int[][] getRows(int start, int end, int[][] array)
 {
	
    int rows = end - start + 1;
		
    int[][] result = new int[rows][];
		
    int index = 0;
		    while(start <= end)
     {
		
        result[index] = array[start];
			
        start++;
			
        index++;
			
    
		}
    return result;
		

	}


}
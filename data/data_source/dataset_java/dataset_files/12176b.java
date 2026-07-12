public class GPTCloneBench  {

 public static int[][] getRows(int start, int end, int[][] arr)
 {
	
    int rows = end - start + 1;
		
    int[][] result = new int[rows][];
		    for(int i = start;
		 i <= end;
		 i++) 
     {
		
        result[i - start] = arr[i];
			
    
		}
    return result;
		

	}


}
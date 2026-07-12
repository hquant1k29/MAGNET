public class GPTCloneBench  {

 public static int[][] getRows(int start, int end, int[][] arr)
 {
	
    int rows = end - start + 1;
		
    int[][] result = new int[rows][];
		
    int cnt = 0;
		    for (int i = start;
		 i <= end;
		 i++) 
     {
		 
        result[cnt++] = arr[i];
			
    
		} 
    return result;
		 

	}


}
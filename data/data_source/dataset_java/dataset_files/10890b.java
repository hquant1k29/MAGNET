public class GPTCloneBench  {

 public static int[][] getRows(int start, int end, int[][] array)
 {
	
    int rows = end - start + 1;
		
    int[][] result = new int[rows][];
		
    int j = 0;
		
    
    for(int i = start;
		 i <= end;
		 i++) 
     {
		
        result[j++] = array[i];
			
    
		}
    return result;
		

	}


}
public class GPTCloneBench  {

 public static int[][] getRows(int start, int end, int[][] array)
 {
	
    int rowSize = end - start + 1;
		
    int[][] result = new int[rowSize][];
		    for(int i=start, cnt = 0;
		 i <= end;
		 i++, cnt++)
     {
		
        result[cnt] = array[i];
			
    
		}
    return result;
		

	}


}
public class GPTCloneBench  {

 public static int [][] getRows(int start, int end, int[][] data) 
 {
	
    int newRowsize = end - start + 1;
		
    int[][] result = new int[newRowsize][];
		
    int index = 0;
		    for(int i = start;
		 i <= end;
		 i++) 
     {
		
        result[index] = data[i];
			
        index++;
			
    
		}
    return result;
		

	}


}
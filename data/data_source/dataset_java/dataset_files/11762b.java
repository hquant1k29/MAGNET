public class GPTCloneBench  {

 public static int[][] getRows(int l, int m, int[][] array) 
 {
	 
    int rows = m - l + 1;
		
    int[][] result = new int[rows][];
		
    int j = 0;
		
    
    for (int i = l;
		 i <= m;
		 i++) 
     {
		 
        result[j++] = array[i];
			
    
		} 
    return result;
		 

	} 


}
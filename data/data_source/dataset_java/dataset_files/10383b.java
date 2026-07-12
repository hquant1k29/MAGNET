public class GPTCloneBench  {

 public static int[][] getRows(int begin, int fin, int [][] array)
 {
	
    int rows = fin - begin + 1;
		
    int[][] result = new int[rows][];
		
    int index = 0;
		    while(begin <= fin)
     {
		
        result[index++] = array[begin++];
			
    
		}
    return result;
		

	}


}
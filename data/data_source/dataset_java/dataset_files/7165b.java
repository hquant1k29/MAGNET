public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j - i + 1][];
		
    int r = 0;
		
    do  {
		
        result[r] = array[i];
			
        r++;
			 i++;
			
    
		} while (i <= j);
		
    return result;
		

	}


}
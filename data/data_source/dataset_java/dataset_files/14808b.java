public class GPTCloneBench  {

 public static int[][] getRows (int i, int j, int[][] array)  {
	
    int[][] result = new int[j-i+1][];
		
    int count = 0;
		
    for(int x = i;
		 x <= j;
		 x++)  {
		
        result[count++] = array[x];
			
    
		}
    return result;
		

	}


}
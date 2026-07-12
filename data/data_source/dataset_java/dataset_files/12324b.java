public class GPTCloneBench  {

 public static double[][] amountOTP (double[][] a, int x) 
 {
	
    // Declare a new double array 
    double[][] b = new double[x][x];
		    // Use Math.min to set x correctly
    int cols = Math.min (x, a.length);
		
    int rows = x;
		    // Create a for loop to go through each element in array a
    int i, j;
		
    for (i = 0;
		 i < cols;
		 i++)
     {
		
        for (j = 0;
			 j < rows;
			 j++) 
         {
			
            // Assign values from a to b
            b[i][j] = a[i][j];
				
        
			}
    
		}    // Return filled double array
    return b;
		

	}


}
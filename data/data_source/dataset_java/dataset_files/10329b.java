public class GPTCloneBench  {

 public static double[][] amountOTP (double[][] a, int x)
 {
	
    // Create a new double array
    double[][] b = new double[x][x];
		    // Use Math.min to set x correctly
    x = Math.min (x, a.length);
		    // Create a for loop to go through each element in array a
    int row, col;
		
    for (row = 0;
		 row < x;
		 row++) 
     {
		
        for (col = 0;
			 col < x;
			 col++) 
         {
			
            // Assign values from a to b
            b[row][col] = a[row][col];
				
        
			}
    
		}    // Return filled double array
    return b;
		

	}


}
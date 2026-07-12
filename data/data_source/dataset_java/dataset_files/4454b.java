public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt ();
		
    int a [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row ++)  {
		
        for (int col = 0;
			 col < n;
			 col ++)  {
			
            a [row][col] = in.nextInt ();
				
        
			}
    
		}
    int l_sum = 0;
		
    int r_sum = 0;
		
    for (int i=0;
		i<n;
		i++)  {
		
        for (int j=0;
			j<n;
			j++)  {
			
            if (i==j)
                l_sum += a[i][j];
				
            if (i+j==n-1)
                r_sum += a[i][j];
				
        
			}
    
		}    
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
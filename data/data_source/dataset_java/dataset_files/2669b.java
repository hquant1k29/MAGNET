public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt ();
		
    int a [][] = new int [n][n];
		
    for (int i = 0;
		 i < n;
		 i ++)  {
		
        for (int j = 0;
			 j < n;
			 j ++)  {
			
            a [i][j] = in.nextInt ();
				
        
			}
    
		}
    int l_sum = 0;
		
    for (int x = 0;
		 x < n;
		 x ++)  {
		
        for (int y = 0;
			 y < n;
			 y ++)  {
			
            if (x == y)
            l_sum += a [x][y] ;
				
        
			}
    
		}
    int r_sum = 0;
		
    for (int x = 0;
		 x < n;
		 x ++)  {
		
        for (int y = 0;
			 y < n;
			 y ++)  {
			
            if (x + y == n - 1)
            r_sum += a [x][y] ;
				
        
			}
    
		}
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
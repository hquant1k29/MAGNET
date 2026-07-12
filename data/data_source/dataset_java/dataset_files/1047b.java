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
		
    for (int b = 0;
		 b < n;
		 b ++)  {
		
        l_sum += a [b] [b] ;
			
    
		}
    int r_sum = 0;
		
    for (int c = 0;
		 c < n;
		 c ++)  {
		
        r_sum += a [n - 1 - c] [c] ;
			
    
		}
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
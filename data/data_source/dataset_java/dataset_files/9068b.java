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
		
    int index = 0;
		
    while (index < n)  {
		
        l_sum += a [index] [index];
			
        index = index + 1;
			
    
		}
    int r_sum = 0;
		
    int index1 = 0;
		
    while (index1 < n)  {
		
        r_sum += a [n - 1 - index1] [index1];
			
        index1 = index1 + 1;
			
    
		}
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
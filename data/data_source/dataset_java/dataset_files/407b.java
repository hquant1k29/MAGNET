public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt ();
		
    int a [] [] = new int [n] [n];
		
    for (int a_i = 0;
		 a_i < n;
		 a_i ++)  {
		
        for (int a_j = 0;
			 a_j < n;
			 a_j ++)  {
			
            a [a_i] [a_j] = in.nextInt ();
				
        
			}
    
		}
    int l_sum = 0;
		
    for (int row = 0;
		 row < n;
		 row ++)  {
		
        l_sum += a [row] [row];
			
    
		}
    int r_sum = 0;
		
    for (int col = n - 1;
		 col >= 0;
		 col --)  {
		
        r_sum += a [col] [n - 1 - col];
			
    
		}
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
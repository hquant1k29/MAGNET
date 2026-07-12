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
		
    int right_index = 0;
		
    while (right_index < n)  {
		
        l_sum += a [right_index] [right_index] ;
			
        right_index++;
			
    
		}
    int r_sum = 0;
		
    int left_index = n - 1;
		
    while (left_index >= 0)  {
		
        r_sum += a [n - 1 - left_index] [left_index] ;
			
        left_index--;
			
    
		}
    int sum = l_sum + r_sum;
		
    System.out.println (sum);
		

	}


}
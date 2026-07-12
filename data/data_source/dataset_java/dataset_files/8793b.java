public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftDiag = n-1;
		
    int rightDiag = 0;
		
    int leftSum = 0;
		
    int rightSum = 0;
		
    int mess [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row++)  {
		
        for (int col = 0;
			 col < n;
			 col++)  {
			
            mess [row][col] = in.nextInt();
				
        
			}
    
		}
    for (int row = 0;
		 row < n;
		 row++)  {
		
        boolean leftFound = false;
			
        boolean rightFound = false;
			
        leftDiag++;
			
        for (int col = 0;
			 col < n;
			 col++)  {
			
            if (leftDiag == col && !leftFound)  {
				
                leftSum = leftSum + mess [row][col];
					
                leftFound = true;
					
            
				}
            if (rightDiag == col && !rightFound)  {
				
                rightSum = rightSum + mess [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightDiag--;
			
    
		}
    int result = leftSum - rightSum;
		
    System.out.println (Math.abs (result));
		

	}


}